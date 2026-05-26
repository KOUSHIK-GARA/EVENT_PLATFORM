package com.eventplatform.event_service.DTOs.TicketCategory;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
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
public class TicketCategoryDTO {
    @NotNull
    private UUID categoryId;
    @NotNull
    private UUID showId;
    @NotBlank
    private String name;
    @NotNull
    private Integer totalCapacity;
    @NotNull
    private BigDecimal price;
}
