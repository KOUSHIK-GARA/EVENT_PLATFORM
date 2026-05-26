package com.eventplatform.event_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="seats", uniqueConstraints = {
        @UniqueConstraint(name="uq_seat_coordinates", columnNames = {"section_id","row_number","seat_number"})
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Seat {
    @Id
    @Column(name="seat_id")
    private UUID seatId;
    @Column(name="section_id", nullable = false)
    private UUID sectionId;
    @Column(name="row_number")
    private int rowNumber;
    @Column(name="seat_number")
    private int seatNumber;
}
