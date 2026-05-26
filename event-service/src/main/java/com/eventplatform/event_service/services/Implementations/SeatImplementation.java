package com.eventplatform.event_service.services.Implementations;


import com.eventplatform.event_service.DTOs.seat.SeatDTO;
import com.eventplatform.event_service.DTOs.seat.SeatRequest;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.Seat;
import com.eventplatform.event_service.repositories.SeatRepository;
import com.eventplatform.event_service.services.SeatService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import com.eventplatform.event_service.utils.Helper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatImplementation implements SeatService {
    private final SeatRepository repository;
    private final ModelMapper modelMapper;
    private final Helper helper;
    @Override
    public SeatDTO addSeat(SeatRequest seatDetails) {
        Seat seat = Seat.builder().sectionId(seatDetails.getSectionId()).seatNumber(seatDetails.getSeatNumber()).rowNumber(seatDetails.getRowNumber()).build();
        seat.setSeatId(UUID.randomUUID());
        this.repository.save(seat);
        return this.helper.convertToSeatDTO(this.modelMapper,seat);
    }

    @Override
    public SeatDTO updateSeat(SeatDTO seatInfo) {
        Seat seat = this.repository.findById(seatInfo.getSeatId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SEAT_UPDATE_ERROR_MSG + " : " + EventServiceConstants.SEAT_NOT_FOUND));
        seat.setSectionId(seatInfo.getSectionId());
        seat.setRowNumber(seatInfo.getRowNumber());
        seat.setSeatNumber(seatInfo.getSeatNumber());
        this.repository.save(seat);
        return this.helper.convertToSeatDTO(this.modelMapper,seat);
    }

    @Override
    public SeatDTO getSeatById(UUID seatId) {
        Seat seat = this.repository.findById(seatId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SEAT_FETCH_ERROR_MSG + " : " + EventServiceConstants.SEAT_NOT_FOUND));
        return this.helper.convertToSeatDTO(this.modelMapper,seat);
    }

    @Override
    public List<SeatDTO> getSeats(UUID sectionId) {
        List<Seat> seats = this.repository.findAll().stream().filter(s -> s.getSectionId().equals(sectionId)).toList();
        return seats.stream().map(s -> this.helper.convertToSeatDTO(this.modelMapper,s)).collect(Collectors.toList());
    }

    @Override
    public void deleteSeat(UUID seatId) {
        Seat seat = this.repository.findById(seatId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SEAT_DELETE_ERROR_MSG + " : " + EventServiceConstants.SEAT_NOT_FOUND));
        this.repository.delete(seat);
    }
}
