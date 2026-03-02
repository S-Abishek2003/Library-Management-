package com.app.service;
import java.util.List;
import java.util.UUID;

import com.app.dto.LibraryRequestDTO;
import com.app.dto.LibraryResponseDTO;

public interface LibraryService {

    LibraryResponseDTO create(UUID institutionId, LibraryRequestDTO request);

    List<LibraryResponseDTO> getAll(UUID institutionId);

    LibraryResponseDTO getById(UUID institutionId, UUID libraryId);

    LibraryResponseDTO update(UUID institutionId, UUID libraryId, LibraryRequestDTO request);

    void delete(UUID institutionId, UUID libraryId);
}