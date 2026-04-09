package com.project.realestate.controller;

import com.project.realestate.dto.ApartmentBuildingResponseDto;
import com.project.realestate.dto.ApartmentResponseDto;
import com.project.realestate.service.ApartmentBuildingService;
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
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApartmentBuildingControllerTest {
    private MockMvc mockMvc;
    private ApartmentBuildingService apartmentBuildingService;
    private ApartmentService apartmentService;

    @BeforeEach
    void setUp() {
        apartmentBuildingService = Mockito.mock(ApartmentBuildingService.class);
        apartmentService = Mockito.mock(ApartmentService.class);

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(
                        new ApartmentBuildingController(apartmentBuildingService, apartmentService)
                )
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .setMessageConverters(new JacksonJsonHttpMessageConverter())
                .build();
    }

    @Test
    void createShouldReturnCreated() throws Exception {
        String requestBody = """
                {
                  "street": "Ленина",
                  "number": 12,
                  "wing": "2"
                }
                """;

        mockMvc.perform(post("/buildings/v1/creat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());

        verify(apartmentBuildingService).create(any());
    }

    @Test
    void createShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        String requestBody = """
                {
                  "street": "",
                  "number": 0,
                  "wing": "2"
                }
                """;

        mockMvc.perform(post("/buildings/v1/creat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getShouldReturnBuildingWhenFound() throws Exception {
        ApartmentBuildingResponseDto responseDto = new ApartmentBuildingResponseDto();
        responseDto.setBuildingId(4L);
        responseDto.setStreet("Мира");
        responseDto.setNumber(20);
        responseDto.setWing("1");
        responseDto.setApartmentIds(Set.of(8L, 9L));

        when(apartmentBuildingService.get(4L)).thenReturn(Optional.of(responseDto));

        mockMvc.perform(get("/buildings/v1/get/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.buildingId").value(4))
                .andExpect(jsonPath("$.street").value("Мира"))
                .andExpect(jsonPath("$.apartmentIds[0]").exists());
    }

    @Test
    void getShouldReturnNotFoundWhenMissing() throws Exception {
        when(apartmentBuildingService.get(4L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/buildings/v1/get/4"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getApartmentsByBuildingShouldReturnApartments() throws Exception {
        ApartmentResponseDto apartmentResponseDto = new ApartmentResponseDto();
        apartmentResponseDto.setApartmentId(8L);
        apartmentResponseDto.setApartmentNumber(25);
        apartmentResponseDto.setEntranceNumber(1);
        apartmentResponseDto.setFloor(5);
        apartmentResponseDto.setRoomsCount(2);
        apartmentResponseDto.setArea(new BigDecimal("54.50"));
        apartmentResponseDto.setPrice(new BigDecimal("7800000.00"));
        apartmentResponseDto.setBuildingId(4L);

        Set<ApartmentResponseDto> apartments = new LinkedHashSet<>();
        apartments.add(apartmentResponseDto);

        when(apartmentService.getByBuildingId(4L)).thenReturn(apartments);

        mockMvc.perform(get("/buildings/v1/put/4/apartments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].apartmentId").value(8))
                .andExpect(jsonPath("$[0].buildingId").value(4));
    }
}
