package com.project.realestate.dto;

import com.project.realestate.model.Application;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ApplicationResponseDto {
    private Long applicationId;
    private Long clientId;
    private Long apartmentId;
    private Application.Status status;
    private LocalDateTime preferredViewingAt;
    private String comment;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
