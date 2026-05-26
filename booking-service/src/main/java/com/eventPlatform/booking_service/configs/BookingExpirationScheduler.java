package com.eventPlatform.booking_service.configs;

import com.eventPlatform.booking_service.services.BookingService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class BookingExpirationScheduler {
    private final BookingService service;
    @Value("${booking.expiration_job.delay}")
    private long baseDelay;
    private final Random random = new Random();

    @PostConstruct
    public void startScheduler() {
        scheduleNext();
    }

    private void scheduleNext() {
        long jitter = (random.nextInt(60000) - 30000); // ±30 seconds
        long nextDelay = this.baseDelay + jitter;
        CompletableFuture.delayedExecutor(nextDelay, TimeUnit.MILLISECONDS)
                .execute(() -> {
                    try {
                        this.service.expireBookings();
                    } finally {
                        scheduleNext();
                    }
                });
    }

}
