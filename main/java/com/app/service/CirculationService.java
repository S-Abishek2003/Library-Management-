package com.app.service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.app.dto.CirculationResponseDTO;

public interface CirculationService {

    CirculationResponseDTO borrowBook(
            String email,
            UUID bookCopyId,
            OffsetDateTime dueDate
    );

    CirculationResponseDTO returnBook(
            UUID circulationId,
            String email
    );

    Page<CirculationResponseDTO> getAllCirculation(
            String keyword,
            Pageable pageable
    );
    
    List<CirculationResponseDTO> getMyCirculation(
            String email,
            String keyword
    );
}