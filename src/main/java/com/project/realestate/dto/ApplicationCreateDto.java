package com.project.realestate.dto;

import com.project.realestate.model.Application;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ApplicationCreateDto {
    @NotNull(message = "Для заявки должен быть указан клиент")
    private Long clientId;

    @NotNull(message = "Для заявки должна быть указана квартира")
    private Long apartmentId;

    private Application.Status status;

    @FutureOrPresent(message = "Дата просмотра не может быть в прошлом")
    private LocalDateTime preferredViewingAt;

    @Size(max = 500, message = "Комментарий не должен превышать 500 символов")
    private String comment;
}
