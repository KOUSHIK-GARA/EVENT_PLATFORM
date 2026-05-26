package com.eventPlatform.booking_service.externalClients;

import com.eventPlatform.booking_service.DTOs.APIResponse;
import com.eventPlatform.booking_service.DTOs.locks.InventoryLockRequest;
import com.eventPlatform.booking_service.DTOs.locks.InventoryLockResponse;
import com.eventPlatform.booking_service.enums.InventoryType;
import com.eventPlatform.booking_service.utils.BookingServiceConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class InventoryServiceClient {

    private final WebClient webClient;

    @Value("${inventory_service.base_uri}")
    private String inventoryServiceBaseURI;


    public InventoryLockResponse reserve(InventoryLockRequest lockRequest){
        boolean isSeatBased = lockRequest.getType().equals(InventoryType.SEAT_BASED);
        String endpoint =  isSeatBased ? BookingServiceConstants.Endpoints.RESERVE_SEAT_ENDPOINT: BookingServiceConstants.Endpoints.RESERVE_CATEGORY_ENDPOINT;
        APIResponse<InventoryLockResponse> response = webClient.post()
                .uri(this.inventoryServiceBaseURI + endpoint)
                .bodyValue(lockRequest)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<APIResponse<InventoryLockResponse>>() {})
                .block();
        return response != null ? response.getData() : null;
    }

    public void release(InventoryLockRequest lockRequest){
        boolean isSeatBased = lockRequest.getType().equals(InventoryType.SEAT_BASED);
        String endpoint =  isSeatBased ? BookingServiceConstants.Endpoints.RELEASE_SEAT_ENDPOINT: BookingServiceConstants.Endpoints.RELEASE_CATEGORY_ENDPOINT;
       webClient.post()
                .uri(this.inventoryServiceBaseURI + endpoint)
                .bodyValue(lockRequest)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
}
