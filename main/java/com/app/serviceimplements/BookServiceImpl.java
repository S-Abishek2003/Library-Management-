package com.app.serviceimplements;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.BookRequestDTO;
import com.app.dto.BookResponseDTO;
import com.app.entity.Book;
import com.app.entity.Library;
import com.app.repository.BookRepository;
import com.app.repository.LibraryRepository;
import com.app.service.BookService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;

    @Override
    public BookResponseDTO create(UUID libraryId, BookRequestDTO request) {

        Library library = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        Book book = Book.builder()
                .library(library)
                .title(request.getTitle())
                .isbn(request.getIsbn())
                .authors(request.getAuthors())
                .publisher(request.getPublisher())
                .edition(request.getEdition())
                .editionYear(request.getEditionYear())
                .genre(request.getGenre())
                .subject(request.getSubject())
                .language(request.getLanguage() != null ? request.getLanguage() : "English")
                .classificationCode(request.getClassificationCode())
                .price(request.getPrice())
                .coverImageUrl(request.getCoverImageUrl())
                .description(request.getDescription())
                .tags(request.getTags())
                .totalCopies(request.getTotalCopies())
                .availableCopies(request.getTotalCopies())
                .build();

        return mapToDTO(bookRepository.save(book));
    }

//    @Override
//    @Transactional(readOnly = true)
//    public List<BookResponseDTO> getAll(UUID libraryId) {
//
//    	  System.out.println("Library ID: " + libraryId);
//    	  System.out.println("Total Book Count In DB: " + bookRepository.count());
//    	  System.out.println("Books In This Library: " + bookRepository.findByLibraryId(libraryId).size());
//    	
//        return bookRepository
//                .findByLibraryId(libraryId)
//                .stream()
//                .map(this::mapToDTO)
//                .toList();
//    }
    
    
    
    public Page<BookResponseDTO> getAll(UUID libraryId, String keyword,Pageable pageable) {

        Page<Book> page;

        if (keyword != null && !keyword.isBlank()) {
            page = bookRepository
                    .findByLibrary_IdAndTitleContainingIgnoreCase(
                            libraryId,
                            keyword,
                            pageable
                    );
        } else {
            page = bookRepository
                    .findByLibrary_Id(libraryId, pageable);
        }
        return page.map(this::mapToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponseDTO getById(UUID libraryId, UUID bookId) {

        Book book = bookRepository
                .findByIdAndLibraryId(bookId, libraryId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        return mapToDTO(book);
    }

    @Override
    public BookResponseDTO update(UUID libraryId,
                                  UUID bookId,
                                  BookRequestDTO request) {

        Book book = bookRepository
                .findByIdAndLibraryId(bookId, libraryId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setAuthors(request.getAuthors());
        book.setPublisher(request.getPublisher());
        book.setEdition(request.getEdition());
        book.setEditionYear(request.getEditionYear());
        book.setGenre(request.getGenre());
        book.setSubject(request.getSubject());
        book.setLanguage(request.getLanguage() != null ? request.getLanguage() : "English");
        book.setClassificationCode(request.getClassificationCode());
        book.setPrice(request.getPrice());
        book.setCoverImageUrl(request.getCoverImageUrl());
        book.setDescription(request.getDescription());
        book.setTags(request.getTags());

        return mapToDTO(bookRepository.save(book));
    }

    @Override
    public void delete(UUID libraryId, UUID bookId) {

        Book book = bookRepository
                .findByIdAndLibraryId(bookId, libraryId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        int issuedCount = book.getTotalCopies() - book.getAvailableCopies();

        if (issuedCount > 0) {
            throw new RuntimeException("Cannot delete book while copies are issued");
        }

        bookRepository.delete(book);
    }

    private BookResponseDTO mapToDTO(Book book) {

        return BookResponseDTO.builder()
                .id(book.getId())
                .libraryId(book.getLibrary().getId())
                .title(book.getTitle())
                .isbn(book.getIsbn())
                .authors(book.getAuthors())
                .publisher(book.getPublisher())
                .edition(book.getEdition())
                .editionYear(book.getEditionYear())
                .genre(book.getGenre())
                .subject(book.getSubject())
                .language(book.getLanguage())
                .classificationCode(book.getClassificationCode())
                .price(book.getPrice())
                .coverImageUrl(book.getCoverImageUrl())
                .description(book.getDescription())
                .tags(book.getTags())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .createdAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .build();
    }
}