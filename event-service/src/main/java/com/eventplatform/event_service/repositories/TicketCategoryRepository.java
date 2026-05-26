package com.eventplatform.event_service.repositories;

import com.eventplatform.event_service.models.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public interface TicketCategoryRepository extends JpaRepository<TicketCategory, UUID> {
    Optional<TicketCategory> findByShowIdAndCategoryId(UUID showId, UUID categoryId);
}