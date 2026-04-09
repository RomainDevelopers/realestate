package com.project.realestate.controller;

import com.project.realestate.dto.ErrorRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @PostMapping("/trigger-error")
    public void triggerError(@Valid @RequestBody ErrorRequest request) {
        Integer errorCode = request.getErrorCode();

        switch (errorCode) {
            case 400:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Некорректный запрос");
            case 401:
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Требуется авторизация");
            case 403:
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Доступ запрещен");
            case 404:
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ресурс не найден");
            case 409:
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Конфликт данных");
            case 422:
                throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Ошибка валидации");
            case 429:
                throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Слишком много запросов");
            case 500:
                throw new RuntimeException("Внутренняя ошибка сервера");
            case 503:
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Сервис недоступен");
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неизвестный код ошибки: " + errorCode);
        }
    }
}
