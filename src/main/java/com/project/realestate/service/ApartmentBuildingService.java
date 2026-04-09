package com.project.realestate.service;

import com.project.realestate.dto.ApartmentBuildingCreateDto;
import com.project.realestate.dto.ApartmentBuildingResponseDto;

import java.util.Optional;

public interface ApartmentBuildingService {
    void create(ApartmentBuildingCreateDto apartmentBuildingCreateDto);
    Optional<ApartmentBuildingResponseDto> get(Long buildingId);
}
