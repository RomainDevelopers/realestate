package com.project.realestate.controller;

import com.project.realestate.dto.ClientResponseDto;
import com.project.realestate.service.ClientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ClientControllerTest {
    private MockMvc mockMvc;
    private ClientService clientService;
    @BeforeEach
    void setUp() {
        clientService = Mockito.mock(ClientService.class);

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(new ClientController(clientService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .setMessageConverters(new JacksonJsonHttpMessageConverter())
                .build();
    }

    @Test
    void createShouldReturnCreated() throws Exception {
        String requestBody = """
                {
                  "firstName": "Ivan",
                  "lastName": "Ivanov",
                  "email": "ivan@example.com",
                  "telephone": "+71234567890"
                }
                """;

        mockMvc.perform(post("/clients/v1/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());

        verify(clientService).create(any());
    }

    @Test
    void createShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        String requestBody = """
                {
                  "firstName": "",
                  "lastName": "Ivanov",
                  "email": "bad-email",
                  "telephone": "123"
                }
                """;

        mockMvc.perform(post("/clients/v1/post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getShouldReturnClientWhenFound() throws Exception {
        ClientResponseDto responseDto = new ClientResponseDto();
        responseDto.setClientId(3L);
        responseDto.setFirstName("Ivan");
        responseDto.setLastName("Ivanov");
        responseDto.setEmail("ivan@example.com");
        responseDto.setTelephone("+71234567890");
        responseDto.setApplicationIds(Set.of(10L, 11L));

        when(clientService.get(3L)).thenReturn(Optional.of(responseDto));

        mockMvc.perform(get("/clients/v1/get/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value(3))
                .andExpect(jsonPath("$.firstName").value("Ivan"))
                .andExpect(jsonPath("$.applicationIds[0]").exists());
    }

    @Test
    void getShouldReturnNotFoundWhenMissing() throws Exception {
        when(clientService.get(3L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/clients/v1/get/3"))
                .andExpect(status().isNotFound());
    }
}
