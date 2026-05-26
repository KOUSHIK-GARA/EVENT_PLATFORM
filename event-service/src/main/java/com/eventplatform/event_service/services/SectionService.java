package com.eventplatform.event_service.services;


import com.eventplatform.event_service.DTOs.section.SectionDTO;
import com.eventplatform.event_service.DTOs.section.SectionRequest;

import java.util.List;
import java.util.UUID;

public interface SectionService {
    public SectionDTO addSection(SectionRequest sectionDetails);
    public SectionDTO updateSection(SectionDTO updatedSectionDetails);
    public SectionDTO getSectionById(UUID sectionId);
    public List<SectionDTO> getSections(UUID venueId);
    public void deleteSection (UUID sectionId);
}
