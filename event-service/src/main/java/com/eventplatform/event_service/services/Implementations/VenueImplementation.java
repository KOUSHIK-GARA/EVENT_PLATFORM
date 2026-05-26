package com.eventplatform.event_service.services.Implementations;

import com.eventplatform.event_service.DTOs.venue.VenueDTO;
import com.eventplatform.event_service.DTOs.venue.VenueRequest;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.Venue;
import com.eventplatform.event_service.repositories.VenueRepository;
import com.eventplatform.event_service.services.VenueService;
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
public class VenueImplementation implements VenueService {
    private final VenueRepository repository;
    private final ModelMapper modelMapper;
    private final Helper helper;


    @Override
    public VenueDTO addVenue(VenueRequest venueDetails) {
        Venue venue = Venue.builder()
                .city(venueDetails.getCity()).name(venueDetails.getName())
                .address(venueDetails.getAddress()).currency(venueDetails.getCurrency())
                .venueType(venueDetails.getVenueType())
                .build();
        venue.setVenueId(UUID.randomUUID());
        this.repository.save(venue);
        return this.helper.convertToVenueDTO(this.modelMapper,venue);
    }

    @Override
    public VenueDTO updateVenue(VenueDTO venueInfo) {
        Venue venue = this.repository.findById(venueInfo.getVenueId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.VENUE_UPDATE_ERROR_MSG + " : " + EventServiceConstants.VENUE_NOT_FOUND));
        venue.setVenueType(venue.getVenueType());
        venue.setCurrency(venueInfo.getCurrency());
        venue.setCity(venueInfo.getCity());
        venue.setName(venueInfo.getName());
        venue.setAddress(venueInfo.getAddress());
        this.repository.save(venue);
        return this.helper.convertToVenueDTO(this.modelMapper,venue);
    }

    @Override
    public VenueDTO getVenueById(UUID venueId) {
        Venue venue = this.repository.findById(venueId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.VENUE_FETCH_ERROR_MSG + " : " + EventServiceConstants.VENUE_NOT_FOUND));
        return this.helper.convertToVenueDTO(this.modelMapper,venue);
    }

    @Override
    public List<VenueDTO> getVenues(String keyword) {
        List<Venue> venues;
        if(keyword == null || keyword.isBlank()){
            venues = this.repository.findAll();
        }
        else{
            venues = this.repository.findAll().stream().filter(v ->  ( v.getCity().contains(keyword) || v.getName().contains(keyword) || v.getVenueType().equals(keyword)) ).collect(Collectors.toList());
        }
        return venues.stream().map(v -> this.helper.convertToVenueDTO(this.modelMapper,v)).collect(Collectors.toList());
    }


    @Override
    public void deleteVenue(UUID venueId) {
        Venue venue = this.repository.findById(venueId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.VENUE_DELETE_ERROR_MSG + " : " + EventServiceConstants.VENUE_NOT_FOUND));
        this.repository.delete(venue);
    }
}
