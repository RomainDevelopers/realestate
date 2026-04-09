package com.project.realestate.controller;

import com.project.realestate.dto.ApplicationResponseDto;
import com.project.realestate.model.Application;
import com.project.realestate.service.ApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApplicationControllerTest {
    private MockMvc mockMvc;
    private ApplicationService applicationService;
    @BeforeEach
    void setUp() {
        applicationService = Mockito.mock(ApplicationService.class);

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(new ApplicationController(applicationService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .setMessageConverters(new JacksonJsonHttpMessageConverter())
                .build();
    }

    @Test
    void createShouldReturnCreated() throws Exception {
        String requestBody = """
                {
                  "clientId": 3,
                  "apartmentId": 9,
                  "preferredViewingAt": "2030-01-01T10:15:30",
                  "comment": "Позвонить заранее"
                }
                """;

        mockMvc.perform(post("/applications/v1/creat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());

        verify(applicationService).create(any());
    }

    @Test
    void createShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        String requestBody = """
                {
                  "clientId": null,
                  "apartmentId": null,
                  "preferredViewingAt": "2020-01-01T10:15:30",
                  "comment": "x"
                }
                """;

        mockMvc.perform(post("/applications/v1/creat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getShouldReturnApplicationWhenFound() throws Exception {
        ApplicationResponseDto responseDto = new ApplicationResponseDto();
        responseDto.setApplicationId(15L);
        responseDto.setClientId(3L);
        responseDto.setApartmentId(9L);
        responseDto.setStatus(Application.Status.CONFIRMED);
        responseDto.setPreferredViewingAt(LocalDateTime.of(2030, 1, 1, 10, 15, 30));
        responseDto.setComment("Позвонить заранее");

        when(applicationService.get(15L)).thenReturn(Optional.of(responseDto));

        mockMvc.perform(get("/applications/v1/get/15"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationId").value(15))
                .andExpect(jsonPath("$.clientId").value(3))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    void getShouldReturnNotFoundWhenMissing() throws Exception {
        when(applicationService.get(15L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/applications/v1/get/15"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateShouldReturnNoContent() throws Exception {
        String requestBody = """
                {
                  "clientId": 4,
                  "apartmentId": 10,
                  "status": "NEW",
                  "preferredViewingAt": "2030-01-01T11:00:00",
                  "comment": "Новый комментарий"
                }
                """;

        mockMvc.perform(put("/applications/v1/put/15")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNoContent());

        verify(applicationService).update(org.mockito.ArgumentMatchers.eq(15L), any());
    }
}
