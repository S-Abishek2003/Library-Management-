package com.app.serviceimplements;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.CirculationResponseDTO;
import com.app.entity.BookCopy;
import com.app.entity.Circulation;
import com.app.entity.User;
import com.app.enums.CirculationAction;
import com.app.enums.CirculationStatus;
import com.app.repository.BookCopyRepository;
import com.app.repository.CirculationRepository;
import com.app.repository.UserRepository;
import com.app.service.CirculationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CirculationServiceImpl implements CirculationService {

    private final CirculationRepository circulationRepository;
    private final BookCopyRepository bookCopyRepository;
    private final UserRepository userRepository;

    @Override
    public CirculationResponseDTO borrowBook(
            String email,
            UUID bookCopyId,
            OffsetDateTime dueDate
    ) {

        if (dueDate == null) {
            throw new RuntimeException("Due date cannot be null");
        }

        if (dueDate.isBefore(OffsetDateTime.now())) {
            throw new RuntimeException("Due date cannot be in the past");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BookCopy bookCopy = bookCopyRepository.findById(bookCopyId)
                .orElseThrow(() -> new RuntimeException("Book copy not found"));

        boolean alreadyIssued =
                circulationRepository
                        .existsByBookCopyIdAndReturnedAtIsNull(bookCopyId);

        if (alreadyIssued) {
            throw new RuntimeException("Book already issued");
        }

        Circulation circulation = Circulation.builder()
                .user(user)
                .bookCopy(bookCopy)
                .action(CirculationAction.ISSUE)
                .status(CirculationStatus.ACTIVE)
                .issuedAt(OffsetDateTime.now())
                .dueDate(dueDate)
                .fineAmount(BigDecimal.ZERO)
                .build();

        Circulation saved = circulationRepository.save(circulation);

        return mapToDTO(saved);
    }

    @Override
    public Page<CirculationResponseDTO> getAllCirculation(
            String keyword,
            Pageable pageable
    ) {

        Page<Circulation> page;

        if (keyword != null && !keyword.isBlank()) {
            page = circulationRepository.searchCirculation(keyword, pageable);
        } else {
            page = circulationRepository.findAll(pageable);
        }

        return page.map(this::mapToDTO);
    }

    @Override
    public List<CirculationResponseDTO> getMyCirculation(
            String email,
            String keyword
    ) 
    {

        List<Circulation> list;

        if (keyword != null && !keyword.isBlank()) {
            list = circulationRepository.searchMyCirculation(email, keyword);
        } else {
            list = circulationRepository.findByUser_Email(email);
        }

        return list.stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public CirculationResponseDTO returnBook(UUID circulationId, String email) {

        Circulation circulation = circulationRepository.findById(circulationId)
                .orElseThrow(() -> new RuntimeException("Circulation not found"));

        if (!circulation.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You are not allowed to return this book");
        }

        if (circulation.getStatus() == CirculationStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        OffsetDateTime now = OffsetDateTime.now();

        circulation.setAction(CirculationAction.RETURN);
        circulation.setReturnedAt(now);
        circulation.setStatus(CirculationStatus.RETURNED);

        BigDecimal fineAmount = BigDecimal.ZERO;

        if (circulation.getDueDate() != null &&
                now.isAfter(circulation.getDueDate())) {

            long overdueDays = ChronoUnit.DAYS.between(
                    circulation.getDueDate().toLocalDate(),
                    now.toLocalDate()
            );

            if (overdueDays > 0) {

                Map<String, Object> settings =
                        circulation.getBookCopy()
                                .getLibrary()
                                .getInstitution()
                                .getSettings();

                Integer finePerDay = 0;

                if (settings != null) {
                    Object fineValue = settings.get("finePerDay");
                    if (fineValue instanceof Number) {
                        finePerDay = ((Number) fineValue).intValue();
                    }
                }

                fineAmount = BigDecimal.valueOf(overdueDays)
                        .multiply(BigDecimal.valueOf(finePerDay));
            }
        }

        circulation.setFineAmount(fineAmount);

        // Optional:
        // circulation.getBookCopy().setAvailable(true);

        Circulation saved = circulationRepository.save(circulation);

        return mapToDTO(saved);
    }

    private CirculationResponseDTO mapToDTO(Circulation circulation) {

        return CirculationResponseDTO.builder()
                .id(circulation.getId())
                .bookTitle(circulation.getBookCopy().getBook().getTitle())
                .accessionNumber(circulation.getBookCopy().getAccessionNumber())
                .libraryName(circulation.getBookCopy().getLibrary().getName())
                .userName(circulation.getUser().getName())
                .status(circulation.getStatus())
                .issuedAt(circulation.getIssuedAt())
                .dueDate(circulation.getDueDate())
                .returnedAt(circulation.getReturnedAt())
                .fineAmount(circulation.getFineAmount())
                .build();
    }
}