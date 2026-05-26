package com.eventPlatform.notification_service.configs;

import com.eventPlatform.notification_service.services.NotificationService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Data
@Component
public class NotificationRetryConfig {
    @Value("${notification.retry.max-retries}")
    private int maxRetries;

    @Value("${notification.retry.initial-delay-seconds}")
    private int initialDelaySeconds;

    private final NotificationService notificationService;

    @Scheduled(fixedDelayString = "${booking.retry.fixed-delay}")
    public void retryFailedNotifications() {
        notificationService.retryFailedNotifications();
    }
}
