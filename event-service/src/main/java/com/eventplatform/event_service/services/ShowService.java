package com.eventplatform.event_service.services;


import com.eventplatform.event_service.DTOs.show.ShowDTO;
import com.eventplatform.event_service.DTOs.show.ShowInfoRequest;
import com.eventplatform.event_service.DTOs.show.ShowInfoResponse;
import com.eventplatform.event_service.DTOs.show.ShowRequest;

import java.util.List;
import java.util.UUID;

public interface ShowService {
    public ShowDTO addShow(ShowRequest showDetails);
    public ShowDTO updateShow(ShowDTO updatedShowDetails);
    public ShowDTO getShowById(UUID showId);
    public List<ShowDTO> getShows(UUID eventId);
    public ShowInfoResponse getShowInfo(ShowInfoRequest requestInfo);
    public void deleteShow (UUID showId);
}