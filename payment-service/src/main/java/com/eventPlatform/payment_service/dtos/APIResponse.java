package com.eventPlatform.payment_service.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class APIResponse<T> {
    private boolean success;
    private T data;
    private String message;
}
