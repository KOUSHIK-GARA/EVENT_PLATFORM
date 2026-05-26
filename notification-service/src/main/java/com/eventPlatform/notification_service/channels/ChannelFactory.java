package com.eventPlatform.notification_service.channels;

import com.eventPlatform.notification_service.enums.ChannelType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChannelFactory {
    private final EmailChannel emailChannel;
    private final SMSChannel smsChannel;
    private final PushChannel pushChannel;

    public NotificationChannel getNotificationChannel(ChannelType type){
        return switch (type){
            case SMS -> this.smsChannel;
            case EMAIL -> this.emailChannel;
            case PUSH -> this.emailChannel;
        };
    }

}
