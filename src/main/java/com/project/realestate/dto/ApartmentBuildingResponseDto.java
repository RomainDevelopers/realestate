package com.project.realestate.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class ApartmentBuildingResponseDto {
    private Long buildingId;
    private String street;
    private int number;
    private String wing;
    private Set<Long> apartmentIds;
}
