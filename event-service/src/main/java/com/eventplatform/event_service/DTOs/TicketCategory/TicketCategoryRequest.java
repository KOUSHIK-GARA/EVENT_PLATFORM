package com.eventplatform.event_service.DTOs.TicketCategory;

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
public class TicketCategoryRequest {
    @NotNull
    private UUID showId;
    @NotEmpty
    private String name;
    @NotNull
    private Integer totalCapacity;
    @NotNull
    private BigDecimal price;
}
