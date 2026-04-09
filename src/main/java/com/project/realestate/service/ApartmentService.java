package com.project.realestate.service;

import com.project.realestate.dto.ApartmentCreateDto;
import com.project.realestate.dto.ApartmentResponseDto;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ApartmentService {
    void create(ApartmentCreateDto apartmentCreateDto);
    Optional<ApartmentResponseDto> get(Long apartmentId);
    Set<ApartmentResponseDto> getByBuildingId(Long buildingId);
}
