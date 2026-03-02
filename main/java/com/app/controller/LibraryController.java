package com.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.app.dto.LibraryRequestDTO;
import com.app.dto.LibraryResponseDTO;
import com.app.service.LibraryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/institutions/{institutionId}/libraries")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService service;

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping
    public ResponseEntity<LibraryResponseDTO> create(
            @PathVariable UUID institutionId,
            @Valid @RequestBody LibraryRequestDTO request) {

        return ResponseEntity.ok(service.create(institutionId, request));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping
    public ResponseEntity<List<LibraryResponseDTO>> getAll(
            @PathVariable UUID institutionId) {

        return ResponseEntity.ok(service.getAll(institutionId));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping("/{libraryId}")
    public ResponseEntity<LibraryResponseDTO> getById(
            @PathVariable UUID institutionId,
            @PathVariable UUID libraryId) {

        return ResponseEntity.ok(service.getById(institutionId, libraryId));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PutMapping("/{libraryId}")
    public ResponseEntity<LibraryResponseDTO> update(
            @PathVariable UUID institutionId,
            @PathVariable UUID libraryId,
            @Valid @RequestBody LibraryRequestDTO request) {

        return ResponseEntity.ok(service.update(institutionId, libraryId, request));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @DeleteMapping("/{libraryId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID institutionId,
            @PathVariable UUID libraryId) {

        service.delete(institutionId, libraryId);
        return ResponseEntity.noContent().build();
    }
}