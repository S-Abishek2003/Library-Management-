package com.app.serviceimplements;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.dto.InstitutionRequestDTO;
import com.app.dto.InstitutionResponseDTO;
import com.app.entity.Institution;
import com.app.repository.InstitutionRepository;
import com.app.service.InstitutionService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InstitutionServiceImpl implements InstitutionService {

    private final InstitutionRepository repository;
    private final ObjectMapper objectMapper;

    @Override
    public InstitutionResponseDTO createInstitution(InstitutionRequestDTO request) {

        if (repository.existsBySlug(request.getSlug())) {
            throw new RuntimeException("Slug already exists");
        }

        Institution institution = Institution.builder()
                .name(request.getName())
                .slug(request.getSlug())
                .logoUrl(request.getLogoUrl())
                .timezone(request.getTimezone() != null ? request.getTimezone() : "Asia/Kolkata")
                .settings(
                        request.getSettings() != null
                                ? request.getSettings()
                                : new HashMap<>()
                )
                .build();

        return mapToDTO(repository.save(institution));
    }

    @Override
    public InstitutionResponseDTO getById(UUID id) {

        Institution institution = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Institution not found"));

        return mapToDTO(institution);
    }

    @Override
    public List<InstitutionResponseDTO> getAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private InstitutionResponseDTO mapToDTO(Institution institution) {

        return InstitutionResponseDTO.builder()
                .id(institution.getId())
                .name(institution.getName())
                .slug(institution.getSlug())
                .logoUrl(institution.getLogoUrl())
                .timezone(institution.getTimezone())
                .settings(institution.getSettings())
                .createdAt(institution.getCreatedAt())
                .updatedAt(institution.getUpdatedAt())
                .build();
    }
}