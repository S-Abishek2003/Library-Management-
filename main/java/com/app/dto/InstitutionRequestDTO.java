package com.app.dto;

import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class InstitutionRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String slug;

    private String logoUrl;

    private String timezone;

    private Map<String, Object> settings;
}
