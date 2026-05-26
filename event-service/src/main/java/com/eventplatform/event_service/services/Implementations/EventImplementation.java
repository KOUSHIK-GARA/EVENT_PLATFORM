package com.eventplatform.event_service.services.Implementations;

import com.eventplatform.event_service.DTOs.event.EventDTO;
import com.eventplatform.event_service.DTOs.event.EventRequest;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.Event;
import com.eventplatform.event_service.repositories.EventRepository;
import com.eventplatform.event_service.repositories.SeatRepository;
import com.eventplatform.event_service.repositories.SectionRepository;
import com.eventplatform.event_service.repositories.TicketCategoryRepository;
import com.eventplatform.event_service.services.EventService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import com.eventplatform.event_service.utils.Helper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventImplementation implements EventService {
    private final EventRepository repository;
    private final ModelMapper modelMapper;
    private final SectionRepository sectionRepository;
    private final SeatRepository seatRepository;
    private final TicketCategoryRepository categoryRepository;
    private final Helper helper;

    @Override
    public EventDTO addEvent(EventRequest eventDetails) {
        Event event = Event.builder().title(eventDetails.getTitle()).eventType(eventDetails.getEventType()).duration(eventDetails.getDuration()).description(eventDetails.getDescription()).build();
        event.setEventId(UUID.randomUUID());
        this.repository.save(event);
        return this.helper.convertToEventDTO(this.modelMapper,event);
    }

    @Override
    public EventDTO updateEvent(EventDTO eventDetails) {
      Event event = this.repository.findById(eventDetails.getEventId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.EVENT_UPDATE_ERROR_MSG + ":" + EventServiceConstants.EVENT_NOT_FOUND));
      event.setTitle(eventDetails.getTitle());
      event.setDescription(eventDetails.getDescription());
      event.setDuration(eventDetails.getDuration());
      event.setEventType(eventDetails.getEventType());
      this.repository.save(event);
      return this.helper.convertToEventDTO(this.modelMapper,event);
    }

    @Override
    public EventDTO getEventById(UUID eventId) {
        Event event = this.repository.findById(eventId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.EVENT_FETCH_ERROR_MSG + " : " + EventServiceConstants.EVENT_NOT_FOUND));
        return this.helper.convertToEventDTO(this.modelMapper,event);
    }

    @Override
    public List<EventDTO> getEvents(String keyword) {
        List<Event> events;
        if(keyword == null || keyword.isBlank()){
            events = this.repository.findAll();
        }
        else {
            events = this.repository.findAll().stream().filter(f -> (f.getTitle().contains(keyword) || f.getEventType().equals(keyword))).toList();
        }
        return events.stream().map(e -> this.helper.convertToEventDTO(this.modelMapper,e)).collect(Collectors.toList());
    }

    @Override
    public void deleteEvent(UUID eventId) {
        Event event = this.repository.findById(eventId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.EVENT_DELETE_ERROR_MSG + " : " + EventServiceConstants.EVENT_NOT_FOUND));
        this.repository.delete(event);
    }
}
