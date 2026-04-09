package com.project.realestate.controller;

import com.project.realestate.dto.ApartmentCreateDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.service.ApartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/apartments")
@RequiredArgsConstructor
public class ApartmentController {
    private final ApartmentService apartmentService;

    @PostMapping("/v1/post")
    public ResponseEntity<Void> create(@RequestBody @Valid ApartmentCreateDto apartmentCreateDto) {
        apartmentService.create(apartmentCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/v1/get/{apartmentId}")
    public ResponseEntity<ApartmentResponseDto> get(@PathVariable Long apartmentId) {
        Optional<ApartmentResponseDto> apartment = apartmentService.get(apartmentId);

        if (apartment.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(apartment.get());
    }
}
