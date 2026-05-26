package com.eventplatform.event_service.utils;

import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryDTO;
import com.eventplatform.event_service.DTOs.event.EventDTO;
import com.eventplatform.event_service.DTOs.seat.SeatDTO;
import com.eventplatform.event_service.DTOs.section.SectionDTO;
import com.eventplatform.event_service.DTOs.show.ShowDTO;
import com.eventplatform.event_service.DTOs.venue.VenueDTO;
import com.eventplatform.event_service.models.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;

@RequiredArgsConstructor
public class Helper {
 

    public EventDTO convertToEventDTO(ModelMapper modelMapper, Event event){
        return modelMapper.map(event, EventDTO.class);
    }

    public Event convertToEvent(ModelMapper modelMapper,EventDTO eventDTO){
        return modelMapper.map(eventDTO, Event.class);
    }

    public ShowDTO convertToShowDTO(ModelMapper modelMapper, Show show){
        return modelMapper.map(show, ShowDTO.class);
    }

    public Show convertToShow(ModelMapper modelMapper,ShowDTO showDTO){
        return modelMapper.map(showDTO, Show.class);
    }


    public VenueDTO convertToVenueDTO(ModelMapper modelMapper, Venue venue){
        return modelMapper.map(venue, VenueDTO.class);
    }

    public Venue convertToVenue(ModelMapper modelMapper,VenueDTO venueDTO){
        return modelMapper.map(venueDTO, Venue.class);
    }

    public SectionDTO convertToSectionDTO(ModelMapper modelMapper, Section section){
        return modelMapper.map(section, SectionDTO.class);
    }

    public Section convertToSection(ModelMapper modelMapper,SectionDTO sectionDTO){
        return modelMapper.map(sectionDTO, Section.class);
    }

    public SeatDTO convertToSeatDTO(ModelMapper modelMapper, Seat seat){
        return modelMapper.map(seat, SeatDTO.class);
    }

    public Seat convertToSeat(ModelMapper modelMapper,SeatDTO seatDTO){
        return modelMapper.map(seatDTO, Seat.class);
    }

    public TicketCategoryDTO convertToCategoryDTO(ModelMapper modelMapper, TicketCategory category){
        return modelMapper.map(category, TicketCategoryDTO.class);
    }

    public TicketCategory convertToCategory(ModelMapper modelMapper,TicketCategoryDTO categoryDTO){
        return modelMapper.map(categoryDTO, TicketCategory.class);
    }


}
