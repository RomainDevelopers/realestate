package com.project.realestate.service;

import com.project.realestate.dto.ClientCreateDto;
import com.project.realestate.dto.ClientResponseDto;

import java.util.Optional;

public interface ClientService {
    void create(ClientCreateDto clientCreateDto);
    Optional<ClientResponseDto> get(Long clientId);
}
