package com.project.realestate.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ApartmentCreateDto {
    @Min(value = 1, message = "Номер квартиры должен быть не меньше 1")
    private int apartmentNumber;

    @Min(value = 1, message = "Номер подъезда должен быть не меньше 1")
    private int entranceNumber;

    @Min(value = 1, message = "Этаж должен быть не меньше 1")
    private int floor;

    @Min(value = 1, message = "Количество комнат должно быть не меньше 1")
    private int roomsCount;

    @NotNull(message = "Площадь квартиры обязательна")
    @DecimalMin(value = "1.0", message = "Площадь квартиры должна быть больше 1.0")
    private BigDecimal area;

    @NotNull(message = "Цена квартиры обязательна")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена квартиры должна быть больше 0")
    private BigDecimal price;

    @NotNull(message = "Для квартиры должен быть указан дом")
    private Long buildingId;
}
