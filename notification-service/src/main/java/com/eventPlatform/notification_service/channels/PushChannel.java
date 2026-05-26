package com.eventPlatform.notification_service.channels;

import com.eventPlatform.notification_service.models.Notification;

public class PushChannel implements NotificationChannel{
    @Override
    public void Send(Notification notification) {
        System.out.println("Sending notification via push : " + notification.getMessage());
    }
}
