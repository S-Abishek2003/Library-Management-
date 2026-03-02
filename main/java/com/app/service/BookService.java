package com.app.service;


import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Pageable;

import com.app.dto.BookRequestDTO;
import com.app.dto.BookResponseDTO;

public interface BookService {

    BookResponseDTO create(UUID libraryId, BookRequestDTO request);

    BookResponseDTO getById(UUID libraryId, UUID bookId);
    
    Page <BookResponseDTO> getAll(UUID libraryId, String keyword,Pageable pageable);
   
    BookResponseDTO update(UUID libraryId, UUID bookId, BookRequestDTO request);

    void delete(UUID libraryId, UUID bookId);

}