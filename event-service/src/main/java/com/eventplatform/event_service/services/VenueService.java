package com.eventplatform.event_service.services;

import com.eventplatform.event_service.DTOs.venue.VenueRequest;
import com.eventplatform.event_service.DTOs.venue.VenueDTO;

import java.util.List;
import java.util.UUID;

public interface VenueService {
    public VenueDTO addVenue(VenueRequest venueDetails);
    public VenueDTO updateVenue(VenueDTO updatedVenueDetails);
    public VenueDTO getVenueById(UUID venueId);
    public List<VenueDTO> getVenues(String keyword);
    public void deleteVenue (UUID venueId);
}
