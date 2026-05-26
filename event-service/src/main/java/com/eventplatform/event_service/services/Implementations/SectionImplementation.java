package com.eventplatform.event_service.services.Implementations;

import com.eventplatform.event_service.DTOs.section.SectionDTO;
import com.eventplatform.event_service.DTOs.section.SectionRequest;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.Section;
import com.eventplatform.event_service.repositories.SectionRepository;
import com.eventplatform.event_service.services.SectionService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import com.eventplatform.event_service.utils.Helper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SectionImplementation implements SectionService {
    private final SectionRepository repository;
    private final ModelMapper modelMapper;
    private final Helper helper;
    @Override
    public SectionDTO addSection(SectionRequest sectionDetails) {
        Section section = Section.builder().price(sectionDetails.getPrice()).name(sectionDetails.getName()).venueId(sectionDetails.getVenueId()).build();
        section.setSectionId(UUID.randomUUID());
        this.repository.save(section);
        return this.helper.convertToSectionDTO(this.modelMapper,section);
    }

    @Override
    public SectionDTO updateSection(SectionDTO sectionInfo) {
        Section section = this.repository.findById(sectionInfo.getSectionId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SECTION_UPDATE_ERROR_MSG + " : " + EventServiceConstants.SECTION_NOT_FOUND));
        section.setName(sectionInfo.getName());
        section.setVenueId(sectionInfo.getVenueId());
        section.setPrice(sectionInfo.getPrice());
        this.repository.save(section);
        return this.helper.convertToSectionDTO(this.modelMapper,section);
    }

    @Override
    public SectionDTO getSectionById(UUID sectionId) {
        Section section = this.repository.findById(sectionId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SECTION_FETCH_ERROR_MSG + " : " + EventServiceConstants.SECTION_NOT_FOUND));
        return this.helper.convertToSectionDTO(this.modelMapper,section);
    }

    @Override
    public List<SectionDTO> getSections(UUID venueId) {
        List<Section> sections = this.repository.findAll().stream().filter(s-> s.getVenueId().equals(venueId)).toList();
        return sections.stream().map(s -> this.helper.convertToSectionDTO(this.modelMapper,s)).collect(Collectors.toList());
    }

    @Override
    public void deleteSection(UUID sectionId) {
        Section section = this.repository.findById(sectionId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.SECTION_DELETE_ERROR_MSG + " : " + EventServiceConstants.SECTION_NOT_FOUND));
        this.repository.delete(section);
    }
}
