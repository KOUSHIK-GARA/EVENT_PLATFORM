package com.eventPlatform.notification_service.repositories;

import com.eventPlatform.notification_service.enums.NotificationStatus;
import com.eventPlatform.notification_service.models.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification,String> {
    List<Notification> findByStatusAndNextRetryTimeBefore(
            NotificationStatus status,
            LocalDateTime time
    );
}
