package com.project.realestate.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApartmentBuildingCreateDto {
    @NotBlank(message = "Улица дома не должна быть пустой")
    @Size(max = 50, message = "Улица дома не должна превышать 50 символов")
    private String street;

    @Min(value = 1, message = "Номер дома должен быть не меньше 1")
    private int number;

    @Size(max = 50, message = "Корпус дома не должен превышать 50 символов")
    private String wing;
}
