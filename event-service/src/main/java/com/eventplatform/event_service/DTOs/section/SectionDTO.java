package com.eventplatform.event_service.DTOs.section;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SectionDTO {
    @NotNull
    private UUID sectionId;
    @NotNull
    private UUID venueId;
    @NotBlank
    private String name;
    @NotNull
    private BigDecimal price;
}
