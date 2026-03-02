package com.app.service;

import java.util.List;
import java.util.UUID;

import com.app.dto.InstitutionRequestDTO;
import com.app.dto.InstitutionResponseDTO;

public interface InstitutionService {

    InstitutionResponseDTO createInstitution(InstitutionRequestDTO request);

    InstitutionResponseDTO getById(UUID id);

    List<InstitutionResponseDTO> getAll();
}