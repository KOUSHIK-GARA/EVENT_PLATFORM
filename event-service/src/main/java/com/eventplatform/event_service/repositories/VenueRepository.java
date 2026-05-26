package com.eventplatform.event_service.repositories;

import com.eventplatform.event_service.models.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VenueRepository extends JpaRepository<Venue, UUID> {

}
