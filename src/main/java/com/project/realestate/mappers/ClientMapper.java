package com.project.realestate.mappers;

import com.project.realestate.dto.ClientCreateDto;
import com.project.realestate.dto.ClientResponseDto;
import com.project.realestate.model.Client;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ClientMapper {
    private final ModelMapper modelMapper;

    public Client toEntity(ClientCreateDto clientCreateDto) {
        return modelMapper.map(clientCreateDto, Client.class);
    }

    public ClientResponseDto toResponseDto(Client client) {
        ClientResponseDto clientResponseDto = new ClientResponseDto();
        clientResponseDto.setClientId(client.getClientId());
        clientResponseDto.setFirstName(client.getFirstName());
        clientResponseDto.setLastName(client.getLastName());
        clientResponseDto.setEmail(client.getEmail());
        clientResponseDto.setTelephone(client.getTelephone());

        Set<Long> applicationIds = client.getApplications()
                .stream()
                .map(application -> application.getApplicationId())
                .collect(Collectors.toSet());
        clientResponseDto.setApplicationIds(applicationIds);

        return clientResponseDto;
    }
}
