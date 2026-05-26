package com.eventplatform.event_service.services;

import com.eventplatform.event_service.DTOs.seat.SeatDTO;
import com.eventplatform.event_service.DTOs.seat.SeatRequest;

import java.util.List;
import java.util.UUID;

public interface SeatService {
    public SeatDTO addSeat(SeatRequest seatDetails);
    public SeatDTO updateSeat(SeatDTO updatedSeatDetails);
    public SeatDTO getSeatById(UUID seatId);
    public List<SeatDTO> getSeats(UUID sectionId);
    public void deleteSeat (UUID seatId);
}