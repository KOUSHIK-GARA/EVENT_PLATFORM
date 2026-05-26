package com.eventplatform.event_service.DTOs.venue;

import com.eventplatform.event_service.enums.VenueType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VenueDTO {
    @NotNull
    private UUID venueId;
    @NotEmpty
    private String name;
    @NotEmpty
    private String currency;
    @NotEmpty
    private String city;
    @NotEmpty
    private String address;
    @NotEmpty
    private VenueType venueType;
}
