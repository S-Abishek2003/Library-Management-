package com.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BookRequestDTO {

    @NotBlank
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

    @NotNull
    private Integer totalCopies;
}
