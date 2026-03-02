package com.app.controller;


import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.BookCopyRequestDTO;
import com.app.dto.BookCopyResponseDTO;
import com.app.service.BookCopyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/books/{bookId}/copies")
@RequiredArgsConstructor
public class BookCopyController {

    private final BookCopyService bookCopyService;

    @PostMapping
    public ResponseEntity<List<BookCopyResponseDTO>> createBookCopy(
    		  @PathVariable UUID bookId,
            @RequestBody BookCopyRequestDTO request
    ) {

        return ResponseEntity.ok(
                bookCopyService.createBookCopies(
                        request.getBookId(),
                        request.getLibraryId(),
                        request.getNumberOfCopies()
                )
        );
    }
}