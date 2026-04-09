package com.project.realestate.service.impl;

import com.project.realestate.dto.ClientCreateDto;
import com.project.realestate.dto.ClientResponseDto;
import com.project.realestate.mappers.ClientMapper;
import com.project.realestate.model.Client;
import com.project.realestate.repository.ClientRepository;
import com.project.realestate.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
@Slf4j
public class ClientServiceImpl implements ClientService {
    private final ClientRepository repository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public void create(ClientCreateDto clientCreateDto) {
        Client client = clientMapper.toEntity(clientCreateDto);
        repository.save(client);
        log.info("Клиент {} {} создан", client.getFirstName(), client.getLastName());
    }

    @Override
    public Optional<ClientResponseDto> get(Long clientId) {
        Optional<Client> client = repository.findById(clientId);

        if (client.isEmpty()) {
            log.info("Клиент не найден");
            return Optional.empty();
        }

        ClientResponseDto responseDto = clientMapper.toResponseDto(client.get());
        log.info("Данные клиента получены");
        return Optional.of(responseDto);
    }
}
