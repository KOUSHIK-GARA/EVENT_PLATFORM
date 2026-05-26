package com.eventplatform.event_service.repositories;

import com.eventplatform.event_service.models.Section;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SectionRepository extends JpaRepository<Section, UUID> {

}
