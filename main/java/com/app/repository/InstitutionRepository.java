package com.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.app.entity.Institution;

public interface InstitutionRepository extends JpaRepository<Institution, UUID> {

    @Query("SELECT i FROM Institution i WHERE i.slug = :slug")
    Optional<Institution> findBySlug(String slug);

    boolean existsBySlug(String slug);
}
