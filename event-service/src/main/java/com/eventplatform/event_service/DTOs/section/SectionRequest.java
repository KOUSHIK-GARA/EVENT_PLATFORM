package com.eventplatform.event_service.DTOs.section;

import jakarta.validation.constraints.NotEmpty;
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
public class SectionRequest {
    @NotNull
    private UUID venueId;
    @NotEmpty
    private String name;
    @NotNull
    private BigDecimal price;
}
