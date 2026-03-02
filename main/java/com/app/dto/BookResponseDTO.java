package com.app.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class BookResponseDTO {

    private UUID id;
    private UUID libraryId;
    private String title;
    private String isbn;
    private String authors;
    private String publisher;
    private String edition;
    private Integer editionYear;
    private String genre;
    private String subject;
    private String language;
    private String classificationCode;
    private BigDecimal price;
    private String coverImageUrl;
    private String description;
    private List<String> tags;
    private Integer totalCopies;
    private Integer availableCopies;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
