package com.project.realestate.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ApartmentResponseDto {
    private Long apartmentId;
    private int apartmentNumber;
    private int entranceNumber;
    private int floor;
    private int roomsCount;
    private BigDecimal area;
    private BigDecimal price;
    private Long buildingId;
}
