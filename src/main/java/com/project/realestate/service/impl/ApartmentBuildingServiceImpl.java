package com.project.realestate.service.impl;

import com.project.realestate.dto.ApartmentBuildingCreateDto;
import com.project.realestate.dto.ApartmentBuildingResponseDto;
import com.project.realestate.mappers.ApartmentBuildingMapper;
import com.project.realestate.model.ApartmentBuilding;
import com.project.realestate.repository.ApartmentBuildingRepository;
import com.project.realestate.service.ApartmentBuildingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
@Slf4j
public class ApartmentBuildingServiceImpl implements ApartmentBuildingService {
    private final ApartmentBuildingRepository repository;
    private final ApartmentBuildingMapper apartmentBuildingMapper;

    @Override
    @Transactional
    public void create(ApartmentBuildingCreateDto apartmentBuildingCreateDto) {
        ApartmentBuilding apartmentBuilding = apartmentBuildingMapper.toEntity(apartmentBuildingCreateDto);
        repository.save(apartmentBuilding);
        log.info(
                "Дом создан: улица={}, номер={}, корпус={}",
                apartmentBuilding.getStreet(),
                apartmentBuilding.getNumber(),
                apartmentBuilding.getWing()
        );
    }

    @Override
    public Optional<ApartmentBuildingResponseDto> get(Long buildingId) {
        Optional<ApartmentBuilding> apartmentBuilding = repository.findById(buildingId);

        if (apartmentBuilding.isEmpty()) {
            log.info("Дом не был найден по id: {}", buildingId);
            return Optional.empty();
        }


        ApartmentBuildingResponseDto responseDto = apartmentBuildingMapper.toResponseDto(apartmentBuilding.get());
        log.info("Получен дом");
        return Optional.of(responseDto);
    }
}
