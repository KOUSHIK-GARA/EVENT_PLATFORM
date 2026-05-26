package com.eventPlatform.notification_service.controllers;

import com.eventPlatform.notification_service.dtos.APIResponse;
import com.eventPlatform.notification_service.dtos.NotificationRequest;
import com.eventPlatform.notification_service.services.NotificationService;
import com.eventPlatform.notification_service.utils.NotificationServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService service;

    @PostMapping(value = "/send-notification")
    public ResponseEntity<APIResponse<Void>> sendNotification(@Valid  @RequestBody NotificationRequest requestInfo){
        this.service.sendNotification(requestInfo);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(NotificationServiceConstants.NOTIFICATION_SENT_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
