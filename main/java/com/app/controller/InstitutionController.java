package com.app.controller;


import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.InstitutionRequestDTO;
import com.app.dto.InstitutionResponseDTO;
import com.app.service.InstitutionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/institutions")
@RequiredArgsConstructor
public class InstitutionController {

    private final InstitutionService service;

    @PostMapping
    public ResponseEntity<InstitutionResponseDTO> create(
            @Valid @RequestBody InstitutionRequestDTO request) {

        return ResponseEntity.ok(service.createInstitution(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstitutionResponseDTO> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<InstitutionResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
