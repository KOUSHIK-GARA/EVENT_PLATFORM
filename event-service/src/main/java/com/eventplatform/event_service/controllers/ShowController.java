package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.APIResponse;
import com.eventplatform.event_service.DTOs.show.ShowDTO;
import com.eventplatform.event_service.DTOs.show.ShowInfoRequest;
import com.eventplatform.event_service.DTOs.show.ShowInfoResponse;
import com.eventplatform.event_service.DTOs.show.ShowRequest;
import com.eventplatform.event_service.services.ShowService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/shows")
@RequiredArgsConstructor
public class ShowController {
    private final ShowService service;


    @PostMapping("/add-show")
    public ResponseEntity<APIResponse<ShowDTO>> createShow(@Valid @RequestBody ShowRequest showInfo){
        ShowDTO newShow = this.service.addShow(showInfo);
        APIResponse<ShowDTO> response = APIResponse.<ShowDTO>builder().success(true).data(newShow).message(EventServiceConstants.SHOW_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-show")
    public ResponseEntity<APIResponse<ShowDTO>> modifyShow(@Valid @RequestBody ShowDTO showInfo){
        ShowDTO updatedShow = this.service.updateShow(showInfo);
        APIResponse<ShowDTO> response = APIResponse.<ShowDTO>builder().success(true).data(updatedShow).message(EventServiceConstants.SHOW_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{showId}")
    public ResponseEntity<APIResponse<ShowDTO>> fetchShowById(@Valid @PathVariable("showId") UUID showId){
        ShowDTO show = this.service.getShowById(showId);
        APIResponse<ShowDTO> response = APIResponse.<ShowDTO>builder().success(true).data(show).message(EventServiceConstants.SHOW_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{eventId}/shows")
    public ResponseEntity<APIResponse<List<ShowDTO>>> fetchShows(@Valid @PathVariable("eventId") UUID eventId){
        List<ShowDTO> shows = this.service.getShows(eventId);
        APIResponse<List<ShowDTO>> response = APIResponse.<List<ShowDTO>>builder().success(true).data(shows).message(EventServiceConstants.SHOWS_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{showId}")
    public ResponseEntity<APIResponse<Void>> removeShow(@Valid @PathVariable("showId") UUID showId){
        this.service.deleteShow(showId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.SHOW_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/show-info")
    public ResponseEntity<APIResponse<ShowInfoResponse>> fetchShowInfo(@Valid @RequestBody ShowInfoRequest requestInfo){
        ShowInfoResponse showInformation = this.service.getShowInfo(requestInfo);
        APIResponse<ShowInfoResponse> response = APIResponse.<ShowInfoResponse>builder().success(true).data(showInformation).message(EventServiceConstants.SHOW_INFO_FETCHED).build();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);

    }

}
