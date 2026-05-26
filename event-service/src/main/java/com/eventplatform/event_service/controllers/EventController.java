package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.*;
import com.eventplatform.event_service.DTOs.event.EventDTO;
import com.eventplatform.event_service.DTOs.event.EventRequest;
import com.eventplatform.event_service.services.EventService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService service;

    @PostMapping("/add-event")
    public ResponseEntity<APIResponse<EventDTO>> createEvent(@Valid @RequestBody EventRequest eventInfo){
        EventDTO newEvent = this.service.addEvent(eventInfo);
        APIResponse<EventDTO> response = APIResponse.<EventDTO>builder().success(true).data(newEvent).message(EventServiceConstants.EVENT_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-event")
    public ResponseEntity<APIResponse<EventDTO>> modifyEvent(@Valid @RequestBody EventDTO eventInfo){
        EventDTO updatedEvent = this.service.updateEvent(eventInfo);
        APIResponse<EventDTO> response = APIResponse.<EventDTO>builder().success(true).data(updatedEvent).message(EventServiceConstants.EVENT_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<APIResponse<EventDTO>> fetchEventById(@Valid @PathVariable("eventId") UUID eventId){
        EventDTO event = this.service.getEventById(eventId);
        APIResponse<EventDTO> response = APIResponse.<EventDTO>builder().success(true).data(event).message(EventServiceConstants.EVENT_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<EventDTO>>> fetchEvents(@Valid @RequestParam(value="keyword",required = false) String keyword){
        List<EventDTO> events = this.service.getEvents(keyword);
        APIResponse<List<EventDTO>> response = APIResponse.<List<EventDTO>>builder().success(true).data(events).message(EventServiceConstants.EVENTS_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<APIResponse<Void>> removeEvent(@Valid @PathVariable("eventId") UUID eventId){
         this.service.deleteEvent(eventId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.EVENT_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
