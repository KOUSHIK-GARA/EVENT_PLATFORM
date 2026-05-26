package com.eventplatform.event_service.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Section {
    @Id
    @Column(name="section_id")
    private UUID sectionId;
    @Column(name="venue_id", nullable = false)
    private UUID venueId;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private BigDecimal price;
}
