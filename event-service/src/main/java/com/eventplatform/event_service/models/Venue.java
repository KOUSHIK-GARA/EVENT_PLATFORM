package com.eventplatform.event_service.models;

import com.eventplatform.event_service.enums.VenueType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name="venues")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venue {
    @Id
    @Column(name="venue_id")
    private UUID venueId;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String currency;

    private String address;
    @Column(name="venue_type", length = 50)
    @Enumerated(EnumType.STRING)
    private VenueType venueType;
}
