package com.project.realestate.service.impl;

import com.project.realestate.dto.ApplicationCreateDto;
import com.project.realestate.dto.ApplicationResponseDto;
import com.project.realestate.mappers.ApplicationMapper;
import com.project.realestate.model.Apartment;
import com.project.realestate.model.Application;
import com.project.realestate.model.Client;
import com.project.realestate.repository.ApartmentRepository;
import com.project.realestate.repository.ApplicationRepository;
import com.project.realestate.repository.ClientRepository;
import com.project.realestate.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
@Slf4j
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository repository;
    private final ClientRepository clientRepository;
    private final ApartmentRepository apartmentRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    @Transactional
    public void create(ApplicationCreateDto applicationCreateDto) {
        Client client = clientRepository.findById(applicationCreateDto.getClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Клиент не найден"));
        Apartment apartment = apartmentRepository.findById(applicationCreateDto.getApartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Квартира не найдена"));

        Application application = applicationMapper.toEntity(applicationCreateDto, client, apartment);
        repository.save(application);

        log.info("Заявка создана для клиента {} {} по квартире {}",
                client.getFirstName(),
                client.getLastName(),
                apartment.getApartmentNumber()
        );
    }

    @Override
    public Optional<ApplicationResponseDto> get(Long applicationId) {
        Optional<Application> application = repository.findById(applicationId);

        if (application.isEmpty()) {
            log.info("Заявка по id {} не найдена", applicationId);
            return Optional.empty();
        }

        ApplicationResponseDto responseDto = applicationMapper.toResponseDto(application.get());
        log.info("Заявка для клиента получена");
        return Optional.of(responseDto);
    }

    @Override
    @Transactional
    public void update(Long applicationId, ApplicationCreateDto applicationCreateDto) {
        Application application = repository.findById(applicationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Заявка не найдена"));
        Client client = clientRepository.findById(applicationCreateDto.getClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Клиент не найден"));
        Apartment apartment = apartmentRepository.findById(applicationCreateDto.getApartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Квартира не найдена"));

        application.setClient(client);
        application.setApartment(apartment);
        application.setStatus(
                applicationCreateDto.getStatus() != null
                        ? applicationCreateDto.getStatus()
                        : Application.Status.NEW
        );
        application.setPreferredViewingAt(applicationCreateDto.getPreferredViewingAt());
        application.setComment(applicationCreateDto.getComment());

        log.info("Заявка обновлена");
        repository.save(application);
    }
}
