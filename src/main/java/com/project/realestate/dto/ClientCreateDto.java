package com.project.realestate.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ClientCreateDto {
    @NotBlank(message = "Имя не должно быть пустым")
    @Size(min = 2, max = 20, message = "Имя должно содержать от 2 до 20 символов")
    @Pattern(
            regexp = "^[A-Za-zА-Яа-яЁё]+(?:[ -][A-Za-zА-Яа-яЁё]+)*$",
            message = "Имя может содержать только буквы, одиночные пробелы и дефисы внутри слова"
    )
    private String firstName;

    @NotBlank(message = "Фамилия не должна быть пустой")
    @Size(min = 2, max = 20, message = "Фамилия должна содержать от 2 до 20 символов")
    @Pattern(
            regexp = "^[A-Za-zА-Яа-яЁё]+(?:[ -][A-Za-zА-Яа-яЁё]+)*$",
            message = "Фамилия может содержать только буквы, одиночные пробелы и дефисы внутри слова"
    )
    private String lastName;

    @NotBlank(message = "Email не должен быть пустым")
    @Email(message = "Email должен быть в корректном формате")
    private String email;

    @NotBlank(message = "Телефон не должен быть пустым")
    @Pattern(
            regexp = "^(\\+7|7|8)\\d{10}$",
            message = "Телефон должен быть в формате российского номера"
    )
    private String telephone;
}
