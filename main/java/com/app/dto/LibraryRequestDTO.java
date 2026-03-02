package com.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LibraryRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String code;
}
