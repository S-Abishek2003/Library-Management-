package com.app.dto;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;



@Data
@Builder
public class InstitutionResponseDTO {

    private UUID id;
    private String name;
    private String slug;
    private String logoUrl;
    private String timezone;
    private Map<String, Object> settings;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}