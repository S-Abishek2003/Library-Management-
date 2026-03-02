package com.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.BookCopy;

public interface BookCopyRepository extends JpaRepository<BookCopy, UUID> {

    boolean existsByAccessionNumber(String accessionNumber);

    Optional<BookCopy> findByAccessionNumber(String accessionNumber);
}
