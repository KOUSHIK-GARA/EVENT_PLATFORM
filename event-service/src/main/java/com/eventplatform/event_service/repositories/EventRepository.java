package com.eventplatform.event_service.repositories;

import com.eventplatform.event_service.models.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
}
