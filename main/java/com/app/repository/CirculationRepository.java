package com.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.entity.Circulation;

public interface CirculationRepository extends JpaRepository<Circulation, UUID> {

    boolean existsByBookCopyIdAndReturnedAtIsNull(UUID bookCopyId);

    @Query("""
           SELECT c FROM Circulation c
           WHERE (:email IS NULL OR c.user.email = :email)
           AND (:keyword IS NULL 
                OR LOWER(c.bookCopy.book.title) 
                LIKE LOWER(CONCAT('%', :keyword, '%')))
           """)
    List<Circulation> searchMyCirculation(String email, String keyword);

    List<Circulation> findByUser_Email(String email);
    
   
    @Query("""
           SELECT c FROM Circulation c
           WHERE (:keyword IS NULL 
                OR LOWER(c.bookCopy.book.title) 
                LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(c.user.name)
                LIKE LOWER(CONCAT('%', :keyword, '%')))
           """)
    Page<Circulation> searchCirculation(String keyword, Pageable pageable);
}