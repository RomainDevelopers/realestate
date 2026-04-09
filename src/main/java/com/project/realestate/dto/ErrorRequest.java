package com.project.realestate.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ErrorRequest {
    @NotNull(message = "Код ошибки обязателен")
    private Integer errorCode;
}
