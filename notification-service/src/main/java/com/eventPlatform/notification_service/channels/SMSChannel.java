package com.eventPlatform.notification_service.channels;

import com.eventPlatform.notification_service.models.Notification;
import org.springframework.stereotype.Component;

@Component
public class SMSChannel implements NotificationChannel{
    @Override
    public void Send(Notification notification) {
        System.out.println("Sending notification via sms : " + notification.getMessage());
    }
}
