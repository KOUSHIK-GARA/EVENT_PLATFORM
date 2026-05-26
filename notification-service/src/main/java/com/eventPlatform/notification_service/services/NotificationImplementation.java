package com.eventPlatform.notification_service.services;

import com.eventPlatform.notification_service.channels.ChannelFactory;
import com.eventPlatform.notification_service.configs.NotificationRetryConfig;
import com.eventPlatform.notification_service.dtos.NotificationRequest;
import com.eventPlatform.notification_service.enums.ChannelType;
import com.eventPlatform.notification_service.enums.NotificationStatus;
import com.eventPlatform.notification_service.models.Notification;
import com.eventPlatform.notification_service.repositories.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationImplementation implements NotificationService{
    private final NotificationRepository repository;
    private final ChannelFactory factory;
    private final NotificationRetryConfig retryConfig;
    private ModelMapper modelMapper;

    @Override
    public void sendNotification(NotificationRequest request) {
        for(ChannelType type : request.getChannels()){
            Notification notification = this.createNotification(type,request);
            try {
                this.factory.getNotificationChannel(type).Send(notification);
                notification.setStatus(NotificationStatus.SENT);
            }catch (Exception exception){
                notification.setStatus(NotificationStatus.FAILED);
                notification.setFailureReason(exception.getMessage());
                this.handleRetry(notification);
            }
            this.repository.save(notification);
        }
    }


    private Notification createNotification(ChannelType type, NotificationRequest requestInfo){
        Notification notification = Notification.builder()
                .status(NotificationStatus.PENDING)
                .channel(type)
                .retryCount(0)
                .userId(requestInfo.getUserId())
                .bookingId(requestInfo.getBookingId())
                .nextRetryTime(null)
                .message(requestInfo.getMessage())
                .createdAt(LocalDateTime.now())
                .build();
        notification = this.repository.save(notification);
        return notification;
    }

    public  void handleRetry(Notification notification){
        int retryCount = notification.getRetryCount() + 1;
        if (retryCount > retryConfig.getMaxRetries()) {
            notification.setStatus(NotificationStatus.FAILED);
            return;
        }
        notification.setRetryCount(retryCount);
        long delay = calculateBackoff(retryCount);
        notification.setNextRetryTime(
                LocalDateTime.now().plusSeconds(delay)
        );
        notification.setStatus(NotificationStatus.RETRY);
    }

    private long calculateBackoff(int retryCount) {
        return retryConfig.getInitialDelaySeconds()
                * (long) Math.pow(2, retryCount);
    }


    @Override
    public void retryFailedNotifications() {
        List<Notification> notifications =
                repository.findByStatusAndNextRetryTimeBefore(
                        NotificationStatus.RETRY,
                        LocalDateTime.now()
                );

        for (Notification notification : notifications) {
            this.sendNotification(this.modelMapper.map(notification, NotificationRequest.class));
        }
    }
}
