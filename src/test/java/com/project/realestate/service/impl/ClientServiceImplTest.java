package com.project.realestate.service.impl;

import com.project.realestate.dto.ClientCreateDto;
import com.project.realestate.dto.ClientResponseDto;
import com.project.realestate.mappers.ClientMapper;
import com.project.realestate.model.Application;
import com.project.realestate.model.Client;
import com.project.realestate.repository.ClientRepository;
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
class ClientServiceImplTest {
    @Mock
    private ClientRepository clientRepository;

    private ClientServiceImpl clientService;

    @BeforeEach
    void setUp() {
        clientService = new ClientServiceImpl(clientRepository, new ClientMapper(new ModelMapper()));
    }

    @Test
    void createShouldSaveMappedClient() {
        ClientCreateDto createDto = new ClientCreateDto();
        createDto.setFirstName("Иван");
        createDto.setLastName("Иванов");
        createDto.setEmail("ivan@example.com");
        createDto.setTelephone("+79991234567");

        clientService.create(createDto);

        ArgumentCaptor<Client> clientCaptor = ArgumentCaptor.forClass(Client.class);
        verify(clientRepository).save(clientCaptor.capture());

        Client savedClient = clientCaptor.getValue();
        assertEquals("Иван", savedClient.getFirstName());
        assertEquals("Иванов", savedClient.getLastName());
        assertEquals("ivan@example.com", savedClient.getEmail());
        assertEquals("+79991234567", savedClient.getTelephone());
    }

    @Test
    void getShouldReturnMappedDtoWithApplicationIds() {
        Client client = new Client();
        client.setClientId(5L);
        client.setFirstName("Иван");
        client.setLastName("Иванов");
        client.setEmail("ivan@example.com");
        client.setTelephone("+79991234567");

        Application firstApplication = new Application();
        firstApplication.setApplicationId(10L);
        Application secondApplication = new Application();
        secondApplication.setApplicationId(11L);
        client.setApplications(Set.of(firstApplication, secondApplication));

        when(clientRepository.findById(5L)).thenReturn(Optional.of(client));

        Optional<ClientResponseDto> result = clientService.get(5L);

        assertTrue(result.isPresent());
        assertEquals(5L, result.get().getClientId());
        assertEquals(Set.of(10L, 11L), result.get().getApplicationIds());
    }

    @Test
    void getShouldReturnEmptyWhenClientDoesNotExist() {
        when(clientRepository.findById(5L)).thenReturn(Optional.empty());

        Optional<ClientResponseDto> result = clientService.get(5L);

        assertTrue(result.isEmpty());
    }
}
