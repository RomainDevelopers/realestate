package com.project.realestate.controller;

import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.service.ApartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApartmentControllerTest {
    private MockMvc mockMvc;
    private ApartmentService apartmentService;

    @BeforeEach
    void setUp() {
        apartmentService = Mockito.mock(ApartmentService.class);

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(new ApartmentController(apartmentService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .setMessageConverters(new JacksonJsonHttpMessageConverter())
                .build();
    }

    @Test
    void createShouldReturnCreated() throws Exception {
        String requestBody = """
                {
                  "apartmentNumber": 15,
                  "entranceNumber": 2,
                  "floor": 9,
                  "roomsCount": 3,
                  "area": 75.5,
                  "price": 12500000.00,
                  "buildingId": 7
                }
                """;

        mockMvc.perform(post("/apartments/v1/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());

        verify(apartmentService).create(any());
    }

    @Test
    void createShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        String requestBody = """
                {
                  "apartmentNumber": 0,
                  "entranceNumber": 0,
                  "floor": 0,
                  "roomsCount": 0,
                  "area": 0.5,
                  "price": 0,
                  "buildingId": null
                }
                """;

        mockMvc.perform(post("/apartments/v1/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getShouldReturnApartmentWhenFound() throws Exception {
        ApartmentResponseDto responseDto = new ApartmentResponseDto();
        responseDto.setApartmentId(11L);
        responseDto.setApartmentNumber(15);
        responseDto.setEntranceNumber(2);
        responseDto.setFloor(9);
        responseDto.setRoomsCount(3);
        responseDto.setArea(new BigDecimal("75.50"));
        responseDto.setPrice(new BigDecimal("12500000.00"));
        responseDto.setBuildingId(7L);

        when(apartmentService.get(11L)).thenReturn(Optional.of(responseDto));

        mockMvc.perform(get("/apartments/v1/get/11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.apartmentId").value(11))
                .andExpect(jsonPath("$.buildingId").value(7))
                .andExpect(jsonPath("$.price").value(12500000.00));
    }

    @Test
    void getShouldReturnNotFoundWhenMissing() throws Exception {
        when(apartmentService.get(11L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/apartments/v1/get/11"))
                .andExpect(status().isNotFound());
    }
}
