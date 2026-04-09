package com.project.realestate.controller;

import com.project.realestate.dto.ApplicationCreateDto;
import com.project.realestate.dto.ApplicationResponseDto;
import com.project.realestate.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping("/v1/creat")
    public ResponseEntity<Void> create(@RequestBody @Valid ApplicationCreateDto applicationCreateDto) {
        applicationService.create(applicationCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/v1/get/{applicationId}")
    public ResponseEntity<ApplicationResponseDto> get(@PathVariable Long applicationId) {
        Optional<ApplicationResponseDto> application = applicationService.get(applicationId);

        if (application.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(application.get());
    }

    @PutMapping("/v1/put/{applicationId}")
    public ResponseEntity<Void> update(
            @PathVariable Long applicationId,
            @RequestBody @Valid ApplicationCreateDto applicationCreateDto
    ) {
        applicationService.update(applicationId, applicationCreateDto);
        return ResponseEntity.noContent().build();
    }
}
