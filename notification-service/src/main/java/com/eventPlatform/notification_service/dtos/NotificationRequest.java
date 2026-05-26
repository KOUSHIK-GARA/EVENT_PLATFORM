package com.eventPlatform.notification_service.dtos;

import com.eventPlatform.notification_service.enums.ChannelType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class NotificationRequest {
    @NotBlank
    private String userId;
    @NotBlank
    private String bookingId;
    @NotBlank
    private String message;
    @NotEmpty
    private List<ChannelType> channels;
}
