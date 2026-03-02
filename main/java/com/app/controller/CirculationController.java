package com.app.controller;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.CirculationResponseDTO;
import com.app.service.CirculationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/circulation")
@RequiredArgsConstructor
public class CirculationController {

    private final CirculationService circulationService;

  
    @PostMapping("/borrow/{bookCopyId}")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public ResponseEntity<CirculationResponseDTO> borrowBook(
            @PathVariable UUID bookCopyId,
            @RequestParam OffsetDateTime dueDate
    ) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                circulationService.borrowBook(
                        email,
                        bookCopyId,
                        dueDate
                )
        );
    }
    
    @PostMapping("/return/{circulationId}")
    @PreAuthorize("hasAnyRole('STUDENT','STAFF','LIBRARIAN')")
    public ResponseEntity<CirculationResponseDTO> returnBook(
            @PathVariable UUID circulationId
    ) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        return ResponseEntity.ok(
                circulationService.returnBook(circulationId, email)
        );
    }
    
    @GetMapping
    @PreAuthorize("hasRole('LIBRARIAN')")
    public ResponseEntity<Page<CirculationResponseDTO>> getAllCirculation(
            Pageable pageable,
            @RequestParam(required = false) String keyword
    ) {

        return ResponseEntity.ok(
                circulationService.getAllCirculation(keyword, pageable)
        );
    }
    
    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('STUDENT','STAFF')")
    public ResponseEntity<List<CirculationResponseDTO>> getMyCirculation(
            @RequestParam(required = false) String keyword
    ) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                circulationService.getMyCirculation(email, keyword)
        );
    }
}