package com.app.controller;
import java.util.UUID;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.BookRequestDTO;
import com.app.dto.BookResponseDTO;
import com.app.repository.UserRepository;
import com.app.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final UserRepository userRepository;

    @PostMapping("/libraries/{libraryId}/books")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public ResponseEntity<BookResponseDTO> addBook(
            @PathVariable UUID libraryId,
            @Valid @RequestBody BookRequestDTO request) {

        return ResponseEntity.ok(
                bookService.create(libraryId, request)
        );
    }
  @GetMapping("/libraries/{libraryId}/books")
    @PreAuthorize("hasAnyRole('STUDENT','STAFF','LIBRARIAN')")
    public ResponseEntity<Page<BookResponseDTO>> getAll(
    		  @PathVariable UUID libraryId,
    		  @RequestParam(required = false) String keyword,
    		  Pageable pageable) {


        return ResponseEntity.ok(
                bookService.getAll(libraryId, keyword, pageable)
        );
    }
 
    @GetMapping("/libraries/{libraryId}/books/{bookId}")
    @PreAuthorize("hasAnyRole('STUDENT','STAFF','LIBRARIAN')")
    public ResponseEntity<BookResponseDTO> getById(
            @PathVariable UUID libraryId,
            @PathVariable UUID bookId) {

        return ResponseEntity.ok(
                bookService.getById(libraryId, bookId)
        );
    }

    @DeleteMapping("/libraries/{libraryId}/books/{bookId}")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public ResponseEntity<Void> deleteBook(
            @PathVariable UUID libraryId,
            @PathVariable UUID bookId) {

        bookService.delete(libraryId, bookId);
        return ResponseEntity.ok().build();
    }
}
