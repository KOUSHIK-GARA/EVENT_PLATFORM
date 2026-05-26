package com.eventplatform.event_service.repositories;

import com.eventplatform.event_service.models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SeatRepository extends JpaRepository<Seat, UUID> {
    List<Seat> findAllByIds(List<UUID> seatIds);
}