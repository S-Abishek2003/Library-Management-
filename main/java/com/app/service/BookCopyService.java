package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.app.dto.BookCopyResponseDTO;
import com.app.entity.Book;
import com.app.entity.BookCopy;
import com.app.entity.Library;
import com.app.repository.BookCopyRepository;
import com.app.repository.BookRepository;
import com.app.repository.LibraryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookCopyService {

    private final BookCopyRepository bookCopyRepository;
    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;

    public List<BookCopyResponseDTO> createBookCopies(
            UUID bookId,
            UUID libraryId,
            int numberOfCopies) {

        if (numberOfCopies <= 0) {
            throw new RuntimeException("Number of copies must be greater than zero");
        }

       
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        
        Library library = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        List<BookCopy> copies = new ArrayList<>();

        for (int i = 0; i < numberOfCopies; i++) {

            String accessionNumber = generateAccessionNumber(i);

            BookCopy copy = BookCopy.builder()
                    .book(book)
                    .library(library)   
                    .accessionNumber(accessionNumber)
                    .build();

            copies.add(copy);
        }

        List<BookCopy> savedCopies = bookCopyRepository.saveAll(copies);

        return savedCopies.stream()
                .map(copy -> BookCopyResponseDTO.builder()
                        .id(copy.getId())
                        .accessionNumber(copy.getAccessionNumber())
                        .bookId(copy.getBook().getId())
                        .build())
                .toList();
    }

    private String generateAccessionNumber(int index) {
        return "ACC-" + System.currentTimeMillis() + "-" + index;
    }
}