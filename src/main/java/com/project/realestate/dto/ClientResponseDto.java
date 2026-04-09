package com.project.realestate.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class ClientResponseDto {
    private Long clientId;
    private String firstName;
    private String lastName;
    private String email;
    private String telephone;
    private Set<Long> applicationIds;
}
