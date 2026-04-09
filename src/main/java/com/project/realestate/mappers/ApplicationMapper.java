package com.project.realestate.mappers;

import com.project.realestate.dto.ApplicationCreateDto;
import com.project.realestate.dto.ApplicationResponseDto;
import com.project.realestate.model.Application;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.Client;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApplicationMapper {
    private final ModelMapper modelMapper;


    public Application toEntity(ApplicationCreateDto applicationCreateDto, Client client,
            Apartment apartment
    ) {
        Application application = new Application();
        application.setClient(client);
        application.setApartment(apartment);
        application.setStatus(
                applicationCreateDto.getStatus() != null
                        ? applicationCreateDto.getStatus()
                        : Application.Status.NEW
        );
        application.setPreferredViewingAt(applicationCreateDto.getPreferredViewingAt());
        application.setComment(applicationCreateDto.getComment());

        return application;
    }

    public ApplicationResponseDto toResponseDto(Application application) {
        return modelMapper.map(application, ApplicationResponseDto.class);
    }
}
