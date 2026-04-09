package com.project.realestate.service.impl;

import com.project.realestate.dto.ApartmentCreateDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.mappers.ApartmentMapper;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.ApartmentBuilding;
import com.project.realestate.repository.ApartmentBuildingRepository;
import com.project.realestate.repository.ApartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class ApartmentServiceImplTest {
    @Mock
    private ApartmentRepository apartmentRepository;
    @Mock
    private ApartmentBuildingRepository apartmentBuildingRepository;

    private ApartmentServiceImpl apartmentService;

    @BeforeEach
    void setUp() {
        apartmentService = new ApartmentServiceImpl(
                apartmentRepository,
                apartmentBuildingRepository,
                new ApartmentMapper(new ModelMapper())
        );
    }

    @Test
    void createShouldSaveApartmentWhenBuildingExists() {
        ApartmentCreateDto createDto = createApartmentDto();
        ApartmentBuilding building = createBuilding(7L);

        when(apartmentBuildingRepository.findById(7L)).thenReturn(Optional.of(building));

        apartmentService.create(createDto);

        ArgumentCaptor<Apartment> apartmentCaptor = ArgumentCaptor.forClass(Apartment.class);
        verify(apartmentRepository).save(apartmentCaptor.capture());

        Apartment savedApartment = apartmentCaptor.getValue();
        assertEquals(15, savedApartment.getApartmentNumber());
        assertEquals(2, savedApartment.getEntranceNumber());
        assertEquals(9, savedApartment.getFloor());
        assertEquals(3, savedApartment.getRoomsCount());
        assertEquals(new BigDecimal("75.50"), savedApartment.getArea());
        assertEquals(new BigDecimal("12500000.00"), savedApartment.getPrice());
        assertSame(building, savedApartment.getBuilding());
    }

    @Test
    void createShouldThrowWhenBuildingDoesNotExist() {
        ApartmentCreateDto createDto = createApartmentDto();

        when(apartmentBuildingRepository.findById(7L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> apartmentService.create(createDto)
        );

        assertEquals(NOT_FOUND, exception.getStatusCode());
        verify(apartmentRepository, never()).save(any());
    }

    @Test
    void getShouldReturnMappedDtoWhenApartmentExists() {
        Apartment apartment = createApartment(11L, 7L);

        when(apartmentRepository.findById(11L)).thenReturn(Optional.of(apartment));

        Optional<ApartmentResponseDto> result = apartmentService.get(11L);

        assertTrue(result.isPresent());
        assertEquals(11L, result.get().getApartmentId());
        assertEquals(7L, result.get().getBuildingId());
        assertEquals(15, result.get().getApartmentNumber());
    }

    @Test
    void getByBuildingIdShouldReturnMappedSetAndSkipNullApartments() {
        Apartment firstApartment = createApartment(1L, 7L);
        Apartment secondApartment = createApartment(2L, 7L);
        Set<Apartment> apartments = new LinkedHashSet<>();
        apartments.add(firstApartment);
        apartments.add(null);
        apartments.add(secondApartment);

        when(apartmentBuildingRepository.findById(7L)).thenReturn(Optional.of(createBuilding(7L)));
        when(apartmentRepository.findAllByBuilding_BuildingId(7L)).thenReturn(apartments);

        Set<ApartmentResponseDto> result = apartmentService.getByBuildingId(7L);

        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(dto -> dto.getApartmentId().equals(1L)));
        assertTrue(result.stream().anyMatch(dto -> dto.getApartmentId().equals(2L)));
    }

    @Test
    void getByBuildingIdShouldThrowWhenBuildingDoesNotExist() {
        when(apartmentBuildingRepository.findById(7L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> apartmentService.getByBuildingId(7L)
        );

        assertEquals(NOT_FOUND, exception.getStatusCode());
        verify(apartmentRepository, never()).findAllByBuilding_BuildingId(anyLong());
    }

    private ApartmentCreateDto createApartmentDto() {
        ApartmentCreateDto dto = new ApartmentCreateDto();
        dto.setApartmentNumber(15);
        dto.setEntranceNumber(2);
        dto.setFloor(9);
        dto.setRoomsCount(3);
        dto.setArea(new BigDecimal("75.50"));
        dto.setPrice(new BigDecimal("12500000.00"));
        dto.setBuildingId(7L);
        return dto;
    }

    private ApartmentBuilding createBuilding(Long buildingId) {
        ApartmentBuilding building = new ApartmentBuilding();
        building.setBuildingId(buildingId);
        building.setStreet("Ленина");
        building.setNumber(10);
        building.setWing("1");
        return building;
    }

    private Apartment createApartment(Long apartmentId, Long buildingId) {
        Apartment apartment = new Apartment();
        apartment.setApartmentId(apartmentId);
        apartment.setApartmentNumber(15);
        apartment.setEntranceNumber(2);
        apartment.setFloor(9);
        apartment.setRoomsCount(3);
        apartment.setArea(new BigDecimal("75.50"));
        apartment.setPrice(new BigDecimal("12500000.00"));
        apartment.setBuilding(createBuilding(buildingId));
        return apartment;
    }
}
