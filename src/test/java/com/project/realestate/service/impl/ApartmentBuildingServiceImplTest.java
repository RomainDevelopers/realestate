package com.project.realestate.service.impl;

import com.project.realestate.dto.ApartmentBuildingCreateDto;
import com.project.realestate.dto.ApartmentBuildingResponseDto;
import com.project.realestate.mappers.ApartmentBuildingMapper;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.ApartmentBuilding;
import com.project.realestate.repository.ApartmentBuildingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ApartmentBuildingServiceImplTest {
    @Mock
    private ApartmentBuildingRepository apartmentBuildingRepository;

    private ApartmentBuildingServiceImpl apartmentBuildingService;

    @BeforeEach
    void setUp() {
        apartmentBuildingService = new ApartmentBuildingServiceImpl(
                apartmentBuildingRepository,
                new ApartmentBuildingMapper(new ModelMapper())
        );
    }

    @Test
    void createShouldSaveMappedBuilding() {
        ApartmentBuildingCreateDto createDto = new ApartmentBuildingCreateDto();
        createDto.setStreet("Ленина");
        createDto.setNumber(12);
        createDto.setWing("2");

        apartmentBuildingService.create(createDto);

        ArgumentCaptor<ApartmentBuilding> buildingCaptor = ArgumentCaptor.forClass(ApartmentBuilding.class);
        verify(apartmentBuildingRepository).save(buildingCaptor.capture());

        ApartmentBuilding savedBuilding = buildingCaptor.getValue();
        assertEquals("Ленина", savedBuilding.getStreet());
        assertEquals(12, savedBuilding.getNumber());
        assertEquals("2", savedBuilding.getWing());
    }

    @Test
    void getShouldReturnMappedDtoWhenBuildingExists() {
        ApartmentBuilding building = new ApartmentBuilding();
        building.setBuildingId(4L);
        building.setStreet("Мира");
        building.setNumber(20);
        building.setWing("1");

        Apartment apartment = new Apartment();
        apartment.setApartmentId(8L);
        building.setApartments(Set.of(apartment));

        when(apartmentBuildingRepository.findById(4L)).thenReturn(Optional.of(building));

        Optional<ApartmentBuildingResponseDto> result = apartmentBuildingService.get(4L);

        assertTrue(result.isPresent());
        assertEquals(4L, result.get().getBuildingId());
        assertEquals("Мира", result.get().getStreet());
        assertEquals(Set.of(8L), result.get().getApartmentIds());
    }

    @Test
    void getShouldReturnEmptyWhenBuildingDoesNotExist() {
        when(apartmentBuildingRepository.findById(4L)).thenReturn(Optional.empty());

        Optional<ApartmentBuildingResponseDto> result = apartmentBuildingService.get(4L);

        assertTrue(result.isEmpty());
    }
}
