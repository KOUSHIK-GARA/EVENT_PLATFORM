package com.eventPlatform.notification_service.models;


import com.eventPlatform.notification_service.enums.ChannelType;
import com.eventPlatform.notification_service.enums.NotificationStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;

@Document(collection = "notifications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    private String notificationId;
    private String userId;
    private String bookingId;
    private String message;
    private NotificationStatus status;
    private ChannelType channel;
    private int retryCount;
    private LocalDateTime nextRetryTime;
    private String failureReason;
    private LocalDateTime createdAt;

}
