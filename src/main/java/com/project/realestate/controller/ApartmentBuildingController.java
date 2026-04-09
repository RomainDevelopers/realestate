package com.project.realestate.controller;

import com.project.realestate.dto.ApartmentBuildingCreateDto;
import com.project.realestate.dto.ApartmentBuildingResponseDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.service.ApartmentBuildingService;
import com.project.realestate.service.ApartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/buildings")
@RequiredArgsConstructor
public class ApartmentBuildingController {
    private final ApartmentBuildingService apartmentBuildingService;
    private final ApartmentService apartmentService;

    @PostMapping("/v1/creat")
    public ResponseEntity<Void> create(@RequestBody @Valid ApartmentBuildingCreateDto apartmentBuildingCreateDto) {
        apartmentBuildingService.create(apartmentBuildingCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/v1/get/{buildingId}")
    public ResponseEntity<ApartmentBuildingResponseDto> get(@PathVariable Long buildingId) {
        Optional<ApartmentBuildingResponseDto> building = apartmentBuildingService.get(buildingId);

        if (building.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(building.get());
    }

    @GetMapping("/v1/put/{buildingId}/apartments")
    public ResponseEntity<Set<ApartmentResponseDto>> getApartmentsByBuilding(@PathVariable Long buildingId) {
        return ResponseEntity.ok(apartmentService.getByBuildingId(buildingId));
    }
}
