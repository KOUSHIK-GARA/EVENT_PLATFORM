package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.APIResponse;
import com.eventplatform.event_service.DTOs.section.SectionRequest;
import com.eventplatform.event_service.DTOs.section.SectionDTO;
import com.eventplatform.event_service.services.SectionService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/sections/")
@RequiredArgsConstructor
public class SectionController {
    private final SectionService service;

    @PostMapping("/add-section")
    public ResponseEntity<APIResponse<SectionDTO>> createSection(@Valid @RequestBody SectionRequest sectionInfo){
        SectionDTO newSection = this.service.addSection(sectionInfo);
        APIResponse<SectionDTO> response = APIResponse.<SectionDTO>builder().success(true).data(newSection).message(EventServiceConstants.SECTION_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-section")
    public ResponseEntity<APIResponse<SectionDTO>> modifySection(@Valid @RequestBody SectionDTO sectionInfo){
        SectionDTO updatedSection = this.service.updateSection(sectionInfo);
        APIResponse<SectionDTO> response = APIResponse.<SectionDTO>builder().success(true).data(updatedSection).message(EventServiceConstants.SECTION_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{sectionId}")
    public ResponseEntity<APIResponse<SectionDTO>> fetchSectionById(@Valid @PathVariable("sectionId") UUID sectionId){
        SectionDTO section = this.service.getSectionById(sectionId);
        APIResponse<SectionDTO> response = APIResponse.<SectionDTO>builder().success(true).data(section).message(EventServiceConstants.SECTION_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{venueId}/sections")
    public ResponseEntity<APIResponse<List<SectionDTO>>> fetchSections(@Valid @PathVariable("venueId") UUID venueId){
        List<SectionDTO> sections = this.service.getSections(venueId);
        APIResponse<List<SectionDTO>> response = APIResponse.<List<SectionDTO>>builder().success(true).data(sections).message(EventServiceConstants.SECTIONS_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{sectionId}")
    public ResponseEntity<APIResponse<Void>> removeSection(@Valid @PathVariable("sectionId") UUID sectionId){
        this.service.deleteSection(sectionId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.SECTION_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
