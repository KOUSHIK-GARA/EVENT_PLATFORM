package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.*;
import com.eventplatform.event_service.DTOs.seat.SeatDTO;
import com.eventplatform.event_service.DTOs.seat.SeatRequest;
import com.eventplatform.event_service.services.SeatService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/seats/")
@RequiredArgsConstructor
public class SeatController {
    private final SeatService service;

    @PostMapping("/add-seat")
    public ResponseEntity<APIResponse<SeatDTO>> createSeat(@Valid @RequestBody SeatRequest seatInfo){
        SeatDTO newSeat = this.service.addSeat(seatInfo);
        APIResponse<SeatDTO> response = APIResponse.<SeatDTO>builder().success(true).data(newSeat).message(EventServiceConstants.SEAT_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-seat")
    public ResponseEntity<APIResponse<SeatDTO>> modifySeat(@Valid @RequestBody SeatDTO seatInfo){
        SeatDTO updatedSeat = this.service.updateSeat(seatInfo);
        APIResponse<SeatDTO> response = APIResponse.<SeatDTO>builder().success(true).data(updatedSeat).message(EventServiceConstants.SEAT_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{seatId}")
    public ResponseEntity<APIResponse<SeatDTO>> fetchSeatById(@Valid @PathVariable("seatId") UUID seatId){
        SeatDTO seat = this.service.getSeatById(seatId);
        APIResponse<SeatDTO> response = APIResponse.<SeatDTO>builder().success(true).data(seat).message(EventServiceConstants.SEAT_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{sectionId}/seats")
    public ResponseEntity<APIResponse<List<SeatDTO>>> fetchSeats(@Valid @PathVariable("sectionId") UUID sectionId){
        List<SeatDTO> seats = this.service.getSeats(sectionId);
        APIResponse<List<SeatDTO>> response = APIResponse.<List<SeatDTO>>builder().success(true).data(seats).message(EventServiceConstants.SEATS_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{seatId}")
    public ResponseEntity<APIResponse<Void>> removeSeat(@Valid @PathVariable("seatId") UUID seatId){
        this.service.deleteSeat(seatId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.SEAT_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
