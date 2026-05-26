package com.eventPlatform.notification_service.channels;

import com.eventPlatform.notification_service.models.Notification;

public interface NotificationChannel {
    public void Send(Notification notification);
}
