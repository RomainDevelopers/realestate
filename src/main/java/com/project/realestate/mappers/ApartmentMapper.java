package com.project.realestate.mappers;

import com.project.realestate.dto.ApartmentCreateDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.ApartmentBuilding;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApartmentMapper {
    private final ModelMapper modelMapper;

    public Apartment toEntity(ApartmentCreateDto apartmentCreateDto, ApartmentBuilding apartmentBuilding) {
        Apartment apartment = new Apartment();
        apartment.setApartmentNumber(apartmentCreateDto.getApartmentNumber());
        apartment.setEntranceNumber(apartmentCreateDto.getEntranceNumber());
        apartment.setFloor(apartmentCreateDto.getFloor());
        apartment.setRoomsCount(apartmentCreateDto.getRoomsCount());
        apartment.setArea(apartmentCreateDto.getArea());
        apartment.setPrice(apartmentCreateDto.getPrice());
        apartment.setBuilding(apartmentBuilding);

        return apartment;
    }

    public ApartmentResponseDto toResponseDto(Apartment apartment) {
        return modelMapper.map(apartment, ApartmentResponseDto.class);
    }
}
