package com.eventPlatform.notification_service.services;

import com.eventPlatform.notification_service.dtos.NotificationRequest;

public interface NotificationService {
    public void sendNotification(NotificationRequest request);
    public void retryFailedNotifications();
}
