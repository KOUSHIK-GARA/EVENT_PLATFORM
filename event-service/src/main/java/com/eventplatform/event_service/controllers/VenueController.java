package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.APIResponse;
import com.eventplatform.event_service.DTOs.venue.VenueRequest;
import com.eventplatform.event_service.DTOs.venue.VenueDTO;
import com.eventplatform.event_service.services.VenueService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService service;

    @PostMapping(value = "/add-venue")
    public ResponseEntity<APIResponse<VenueDTO>> createVenue(@Valid @RequestBody VenueRequest venueInfo){
        VenueDTO newVenue = this.service.addVenue(venueInfo);
        APIResponse<VenueDTO> response = APIResponse.<VenueDTO>builder().success(true).data(newVenue).message(EventServiceConstants.VENUE_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(value = "/update-venue")
    public ResponseEntity<APIResponse<VenueDTO>> modifyVenue(@Valid @RequestBody VenueDTO updatedVenueInfo){
        VenueDTO updatedVenue = this.service.updateVenue(updatedVenueInfo);
        APIResponse<VenueDTO> response = APIResponse.<VenueDTO>builder().success(true).data(updatedVenue).message(EventServiceConstants.VENUE_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping(value = "/{venueId}")
    public ResponseEntity<APIResponse<VenueDTO>> fetchVenueById(@Valid @PathVariable("venueId")UUID venueId){
        VenueDTO venue = this.service.getVenueById(venueId);
        APIResponse<VenueDTO> response = APIResponse.<VenueDTO>builder().success(true).data(venue).message(EventServiceConstants.VENUE_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<VenueDTO>>> fetchAllVenues(@Valid @RequestParam(value = "keyword", required = false)String keyword){
        List<VenueDTO> venues = this.service.getVenues(keyword);
        APIResponse<List<VenueDTO>> response = APIResponse.<List<VenueDTO>>builder().success(true).data(venues).message(EventServiceConstants.VENUES_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping(value = "/{venueId}")
    public ResponseEntity<APIResponse<Void>> removeVenue(@Valid @PathVariable("venueId") UUID venueId){
        this.service.deleteVenue(venueId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.VENUE_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
