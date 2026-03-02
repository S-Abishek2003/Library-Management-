package com.app.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, UUID> {

    List<Library> findByInstitutionId(UUID institutionId);

    Optional<Library> findByIdAndInstitutionId(UUID id, UUID institutionId);

    boolean existsByInstitutionIdAndCode(UUID institutionId, String code);
}