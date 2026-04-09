package com.project.realestate.service;

import com.project.realestate.dto.ApplicationCreateDto;
import com.project.realestate.dto.ApplicationResponseDto;

import java.util.Optional;

public interface ApplicationService {
    void create(ApplicationCreateDto applicationCreateDto);
    Optional<ApplicationResponseDto> get(Long applicationId);
    void update(Long applicationId, ApplicationCreateDto applicationCreateDto);
}
