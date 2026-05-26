package com.eventplatform.event_service.services;

import com.eventplatform.event_service.DTOs.event.EventDTO;
import com.eventplatform.event_service.DTOs.event.EventRequest;

import java.util.List;
import java.util.UUID;

public interface EventService {
    public EventDTO addEvent(EventRequest eventDetails);
    public EventDTO updateEvent(EventDTO updatedEventDetails);
    public EventDTO getEventById(UUID eventId);
    public List<EventDTO> getEvents(String keyword);
    public void deleteEvent (UUID eventId);
}
