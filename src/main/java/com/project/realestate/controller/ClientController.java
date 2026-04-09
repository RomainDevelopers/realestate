package com.project.realestate.controller;

import com.project.realestate.dto.ClientCreateDto;
import com.project.realestate.dto.ClientResponseDto;
import com.project.realestate.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @PostMapping("/v1/post")
    public ResponseEntity<Void> create(@RequestBody @Valid ClientCreateDto clientCreateDto) {
        clientService.create(clientCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/v1/get/{clientId}")
    public ResponseEntity<ClientResponseDto> get(@PathVariable Long clientId) {
        Optional<ClientResponseDto> client = clientService.get(clientId);

        if (client.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(client.get());
    }
}
