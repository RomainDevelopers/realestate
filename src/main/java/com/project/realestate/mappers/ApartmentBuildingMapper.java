package com.project.realestate.mappers;

import com.project.realestate.dto.ApartmentBuildingCreateDto;
import com.project.realestate.dto.ApartmentBuildingResponseDto;
import com.project.realestate.model.ApartmentBuilding;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ApartmentBuildingMapper {
    private final ModelMapper mapper;

    public ApartmentBuilding toEntity(ApartmentBuildingCreateDto apartmentBuildingCreateDto){
        return mapper.map(apartmentBuildingCreateDto, ApartmentBuilding.class);
    }

    public ApartmentBuildingResponseDto toResponseDto(ApartmentBuilding apartmentBuilding) {
        ApartmentBuildingResponseDto responseDto = mapper.map(apartmentBuilding, ApartmentBuildingResponseDto.class);
        Set<Long> apartmentIds = apartmentBuilding.getApartments() == null
                ? Set.of()
                : apartmentBuilding.getApartments().stream()
                .filter(apartment -> apartment != null && apartment.getApartmentId() != null)
                .map(apartment -> apartment.getApartmentId())
                .collect(Collectors.toSet());
        responseDto.setApartmentIds(apartmentIds);

        return responseDto;
    }
}
