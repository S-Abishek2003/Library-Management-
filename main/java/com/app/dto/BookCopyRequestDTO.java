package com.app.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class BookCopyRequestDTO {

    private UUID libraryId;
    private UUID bookId;
    private int numberOfCopies;
}
