package com.eventPlatform.booking_service.externalClients;

import com.eventPlatform.booking_service.DTOs.*;
import com.eventPlatform.booking_service.DTOs.showInfo.ShowInfoRequest;
import com.eventPlatform.booking_service.DTOs.showInfo.ShowInfoResponse;
import com.eventPlatform.booking_service.utils.BookingServiceConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class EventServiceClient {
    private final WebClient webClient;

    @Value("${event_service.base_uri}")
    private String eventServiceBaseURI;


    public ShowInfoResponse fetchShowInfo(UUID showId, List<UUID> seatIds, UUID categoryId){
        APIResponse<ShowInfoResponse> response =  this.webClient.post()
                .uri(this.eventServiceBaseURI + BookingServiceConstants.Endpoints.FETCH_SHOW_DETAILS_ENDPOINT)
                .bodyValue(new ShowInfoRequest(showId, seatIds, categoryId))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<APIResponse<ShowInfoResponse>>() {})
                .block();
        return response != null ? response.getData() : null;
    }

}
