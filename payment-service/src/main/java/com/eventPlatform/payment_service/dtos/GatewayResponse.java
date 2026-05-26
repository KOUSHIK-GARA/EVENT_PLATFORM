package com.eventPlatform.payment_service.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GatewayResponse {
    private boolean success;
    private String responseCode;
    private String gatewayTransactionId;

}
