package com.app.dto;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookCopyResponseDTO {

    private UUID id;
    private String accessionNumber;
    private UUID bookId;
}
