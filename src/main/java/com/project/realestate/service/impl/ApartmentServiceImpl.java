package com.project.realestate.service.impl;

import com.project.realestate.dto.ApartmentCreateDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.mappers.ApartmentMapper;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.ApartmentBuilding;
import com.project.realestate.repository.ApartmentBuildingRepository;
import com.project.realestate.repository.ApartmentRepository;
import com.project.realestate.service.ApartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
@Slf4j
public class ApartmentServiceImpl implements ApartmentService {
    private final ApartmentRepository repository;
    private final ApartmentBuildingRepository apartmentBuildingRepository;
    private final ApartmentMapper apartmentMapper;

    @Override
    @Transactional
    public void create(ApartmentCreateDto apartmentCreateDto) {
        ApartmentBuilding apartmentBuilding = apartmentBuildingRepository.findById(apartmentCreateDto.getBuildingId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Дом не найден"));

        Apartment apartment = apartmentMapper.toEntity(apartmentCreateDto, apartmentBuilding);
        repository.save(apartment);
        log.info("Квартира {} создана", apartment.getApartmentNumber());
    }

    @Override
    public Optional<ApartmentResponseDto> get(Long apartmentId) {
        Optional<Apartment> apartment = repository.findById(apartmentId);

        if (apartment.isEmpty()) {
            log.info("Квартира не найдена");
            return Optional.empty();
        }

        ApartmentResponseDto responseDto = apartmentMapper.toResponseDto(apartment.get());
        log.info("Квартира получена");
        return Optional.of(responseDto);
    }

    @Override
    public Set<ApartmentResponseDto> getByBuildingId(Long buildingId) {
        apartmentBuildingRepository.findById(buildingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Дом не найден"));

        Set<Apartment> apartments = repository.findAllByBuilding_BuildingId(buildingId);
        Set<ApartmentResponseDto> response = new HashSet<>();

        for (Apartment apartment : apartments) {
            if(apartment != null) {
                response.add(apartmentMapper.toResponseDto(apartment));
            }
        }

        return response;
    }
}
