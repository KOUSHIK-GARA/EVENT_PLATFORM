package com.eventplatform.event_service.services.Implementations;

import com.eventplatform.event_service.DTOs.show.ShowDTO;
import com.eventplatform.event_service.DTOs.show.ShowInfoRequest;
import com.eventplatform.event_service.DTOs.show.ShowInfoResponse;
import com.eventplatform.event_service.DTOs.show.ShowRequest;
import com.eventplatform.event_service.enums.ShowStatus;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.*;
import com.eventplatform.event_service.repositories.*;
import com.eventplatform.event_service.services.ShowService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import com.eventplatform.event_service.utils.Helper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShowImplementation implements ShowService {
    private final ShowRepository repository;
    private final SectionRepository sectionRepository;
    private final SeatRepository seatRepository;
    private final VenueRepository venueRepository;
    private final TicketCategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final Helper helper;

    @Override
    public ShowDTO addShow(ShowRequest showDetails) {
        Show show = Show.builder().eventId(showDetails.getEventId()).status(ShowStatus.SCHEDULED).endTime(showDetails.getEndTime()).startTime(showDetails.getStartTime()).build();
        show.setShowId(UUID.randomUUID());
        this.repository.save(show);
        return this.helper.convertToShowDTO(this.modelMapper,show);
    }

    @Override
    public ShowDTO updateShow(ShowDTO showInfo) {
        Show show = this.repository.findById(showInfo.getShowId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SHOW_UPDATE_ERROR_MSG + " : " + EventServiceConstants.SHOW_NOT_FOUND));
        show.setStatus(showInfo.getStatus());
        show.setEndTime(showInfo.getEndTime());
        show.setStartTime(showInfo.getStartTime());
        show.setEventId(showInfo.getEventId());
        this.repository.save(show);
        return this.helper.convertToShowDTO(this.modelMapper,show);
    }

    @Override
    public ShowDTO getShowById(UUID showId) {
        Show show = this.repository.findById(showId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SHOW_FETCH_ERROR_MSG + " : " + EventServiceConstants.SHOW_NOT_FOUND));
        return this.helper.convertToShowDTO(this.modelMapper,show);
    }

    @Override
    public List<ShowDTO> getShows(UUID eventId) {
        List<Show> shows = this.repository.findAll().stream().filter(s -> s.getEventId().equals(eventId)).toList();
        return shows.stream().map(u -> this.helper.convertToShowDTO(this.modelMapper,u)).collect(Collectors.toList());
    }

    @Override
    public void deleteShow(UUID showId) {
        Show show = this.repository.findById(showId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SHOW_DELETE_ERROR_MSG + " : " + EventServiceConstants.SHOW_NOT_FOUND));
        this.repository.delete(show);
    }

    @Override
    public ShowInfoResponse getShowInfo(ShowInfoRequest requestInfo) {
        ShowInfoResponse response;
        Show show = this.repository.findById(requestInfo.getShowId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.INVALID_SHOW_REQUEST + " : " + EventServiceConstants.SHOW_NOT_FOUND));
        Venue venue = this.venueRepository.findById(show.getVenueId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.VENUE_NOT_FOUND));
        if (requestInfo.getCategoryId() == null) {
            Map<UUID, BigDecimal> seatPrices = new HashMap<>();
            List<Seat> seats = this.seatRepository.findAllByIds(requestInfo.getSeatIds());
            for (Seat s : seats) {
                Section section = this.sectionRepository.findById(s.getSectionId()).orElseThrow(() -> new ResourceNotFoundException(EventServiceConstants.SECTION_FETCH_ERROR_MSG + " : " + EventServiceConstants.SECTION_NOT_FOUND));
                seatPrices.put(s.getSeatId(), section.getPrice());
            }
            response = ShowInfoResponse.builder()
                    .showId(show.getShowId())
                    .showStatus(show.getStatus())
                    .venueType(venue.getVenueType())
                    .currency(venue.getCurrency())
                    .seatPrices(seatPrices)
                    .categoryPrice(null)
                    .build();
        }
        else {
            TicketCategory category = this.categoryRepository.findByShowIdAndCategoryId(requestInfo.getShowId(), requestInfo.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException(EventServiceConstants.INVALID_SHOW_REQUEST));
            response = ShowInfoResponse.builder()
                    .showId(show.getShowId())
                    .showStatus(show.getStatus())
                    .venueType(venue.getVenueType())
                    .currency(venue.getCurrency())
                    .seatPrices(null)
                    .categoryPrice(category.getPrice())
                    .build();
        }
        return  response;

    }
}
