package com.app.serviceimplements;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.dto.LibraryRequestDTO;
import com.app.dto.LibraryResponseDTO;
import com.app.entity.Institution;
import com.app.entity.Library;
import com.app.repository.InstitutionRepository;
import com.app.repository.LibraryRepository;
import com.app.service.LibraryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository libraryRepository;
    private final InstitutionRepository institutionRepository;

    @Override
    public LibraryResponseDTO create(UUID institutionId, LibraryRequestDTO request) {

        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new RuntimeException("Institution not found"));

        if (libraryRepository.existsByInstitutionIdAndCode(institutionId, request.getCode())) {
            throw new RuntimeException("Library code already exists in this institution");
        }

        Library library = Library.builder()
                .name(request.getName())
                .code(request.getCode())
                .institution(institution)
                .build();

        return mapToDTO(libraryRepository.save(library));
    }

    @Override
    public List<LibraryResponseDTO> getAll(UUID institutionId) {
        return libraryRepository.findByInstitutionId(institutionId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LibraryResponseDTO getById(UUID institutionId, UUID libraryId) {

        Library library = libraryRepository
                .findByIdAndInstitutionId(libraryId, institutionId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        return mapToDTO(library);
    }

    @Override
    public LibraryResponseDTO update(UUID institutionId, UUID libraryId,
                                     LibraryRequestDTO request) {

        Library library = libraryRepository
                .findByIdAndInstitutionId(libraryId, institutionId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        library.setName(request.getName());
        library.setCode(request.getCode());

        return mapToDTO(libraryRepository.save(library));
    }

    @Override
    public void delete(UUID institutionId, UUID libraryId) {

        Library library = libraryRepository
                .findByIdAndInstitutionId(libraryId, institutionId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        libraryRepository.delete(library);
    }

    private LibraryResponseDTO mapToDTO(Library library) {
        return LibraryResponseDTO.builder()
                .id(library.getId())
                .name(library.getName())
                .code(library.getCode())
                .build();
    }
}
