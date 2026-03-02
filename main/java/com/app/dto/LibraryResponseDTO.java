package com.app.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class LibraryResponseDTO {

    private UUID id;
    private String name;
    private String code;
}
