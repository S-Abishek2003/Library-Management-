package com.app.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

import com.app.enums.CirculationStatus;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CirculationResponseDTO {

    private UUID id;

    private String bookTitle;
    private String accessionNumber;

    private String libraryName;

    private String userName;

    private CirculationStatus status;

    private OffsetDateTime issuedAt;
    private OffsetDateTime dueDate;
    private OffsetDateTime returnedAt;

    private BigDecimal fineAmount;
}

