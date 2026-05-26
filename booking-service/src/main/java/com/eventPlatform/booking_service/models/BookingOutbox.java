package com.eventPlatform.booking_service.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="booking_outbox")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingOutbox {
    @Column(name = "outbox_id")
    private UUID outboxId;
    @Column(name = "aggregate_id")
    private String aggregateId;
    @Column(name = "event_type")
    private String eventType;
    @Column(columnDefinition = "TEXT")
    private String payload;
    private String status;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.publishedAt = LocalDateTime.now();
    }

}
