package com.project.realestate.service.impl;

import com.project.realestate.dto.ApplicationCreateDto;
import com.project.realestate.dto.ApplicationResponseDto;
import com.project.realestate.mappers.ApplicationMapper;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.Application;
import com.project.realestate.model.Client;
import com.project.realestate.repository.ApartmentRepository;
import com.project.realestate.repository.ApplicationRepository;
import com.project.realestate.repository.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceImplTest {
    @Mock
    private ApplicationRepository applicationRepository;
    @Mock
    private ClientRepository clientRepository;
    @Mock
    private ApartmentRepository apartmentRepository;

    private ApplicationServiceImpl applicationService;

    @BeforeEach
    void setUp() {
        applicationService = new ApplicationServiceImpl(
                applicationRepository,
                clientRepository,
                apartmentRepository,
                new ApplicationMapper(new ModelMapper())
        );
    }

    @Test
    void createShouldSaveApplicationWithDefaultStatus() {
        ApplicationCreateDto createDto = createApplicationDto();
        Client client = createClient(3L);
        Apartment apartment = createApartment(9L);

        when(clientRepository.findById(3L)).thenReturn(Optional.of(client));
        when(apartmentRepository.findById(9L)).thenReturn(Optional.of(apartment));

        applicationService.create(createDto);

        ArgumentCaptor<Application> applicationCaptor = ArgumentCaptor.forClass(Application.class);
        verify(applicationRepository).save(applicationCaptor.capture());

        Application savedApplication = applicationCaptor.getValue();
        assertSame(client, savedApplication.getClient());
        assertSame(apartment, savedApplication.getApartment());
        assertEquals(Application.Status.NEW, savedApplication.getStatus());
        assertEquals(createDto.getPreferredViewingAt(), savedApplication.getPreferredViewingAt());
        assertEquals("Позвонить за час", savedApplication.getComment());
    }

    @Test
    void createShouldThrowWhenClientDoesNotExist() {
        ApplicationCreateDto createDto = createApplicationDto();

        when(clientRepository.findById(3L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> applicationService.create(createDto)
        );

        assertEquals(NOT_FOUND, exception.getStatusCode());
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void getShouldReturnMappedDtoWhenApplicationExists() {
        Application application = createApplication(15L, 3L, 9L);

        when(applicationRepository.findById(15L)).thenReturn(Optional.of(application));

        Optional<ApplicationResponseDto> result = applicationService.get(15L);

        assertTrue(result.isPresent());
        assertEquals(15L, result.get().getApplicationId());
        assertEquals(3L, result.get().getClientId());
        assertEquals(9L, result.get().getApartmentId());
        assertEquals(Application.Status.CONFIRMED, result.get().getStatus());
    }

    @Test
    void updateShouldChangeFieldsAndUseDefaultStatusWhenDtoStatusIsNull() {
        Application application = createApplication(15L, 3L, 9L);
        Client newClient = createClient(4L);
        Apartment newApartment = createApartment(10L);
        ApplicationCreateDto updateDto = createApplicationDto();
        updateDto.setClientId(4L);
        updateDto.setApartmentId(10L);
        updateDto.setStatus(null);
        updateDto.setComment("Новый комментарий");

        when(applicationRepository.findById(15L)).thenReturn(Optional.of(application));
        when(clientRepository.findById(4L)).thenReturn(Optional.of(newClient));
        when(apartmentRepository.findById(10L)).thenReturn(Optional.of(newApartment));

        applicationService.update(15L, updateDto);

        assertSame(newClient, application.getClient());
        assertSame(newApartment, application.getApartment());
        assertEquals(Application.Status.NEW, application.getStatus());
        assertEquals("Новый комментарий", application.getComment());
        verify(applicationRepository).save(application);
    }

    @Test
    void updateShouldThrowWhenApplicationDoesNotExist() {
        ApplicationCreateDto updateDto = createApplicationDto();
        when(applicationRepository.findById(15L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> applicationService.update(15L, updateDto)
        );

        assertEquals(NOT_FOUND, exception.getStatusCode());
        verify(applicationRepository, never()).save(any());
    }

    private ApplicationCreateDto createApplicationDto() {
        ApplicationCreateDto dto = new ApplicationCreateDto();
        dto.setClientId(3L);
        dto.setApartmentId(9L);
        dto.setPreferredViewingAt(LocalDateTime.now().plusDays(1));
        dto.setComment("Позвонить за час");
        return dto;
    }

    private Client createClient(Long clientId) {
        Client client = new Client();
        client.setClientId(clientId);
        client.setFirstName("Иван");
        client.setLastName("Иванов");
        return client;
    }

    private Apartment createApartment(Long apartmentId) {
        Apartment apartment = new Apartment();
        apartment.setApartmentId(apartmentId);
        apartment.setApartmentNumber(25);
        apartment.setBuilding(new com.project.realestate.model.ApartmentBuilding());
        apartment.getBuilding().setBuildingId(7L);
        return apartment;
    }

    private Application createApplication(Long applicationId, Long clientId, Long apartmentId) {
        Application application = new Application();
        application.setApplicationId(applicationId);
        application.setClient(createClient(clientId));
        application.setApartment(createApartment(apartmentId));
        application.setStatus(Application.Status.CONFIRMED);
        application.setPreferredViewingAt(LocalDateTime.now().plusDays(2));
        application.setComment("Старый комментарий");
        application.setCreatedAt(LocalDateTime.now().minusDays(1));
        application.setUpdatedAt(LocalDateTime.now());
        return application;
    }
}
