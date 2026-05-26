package com.eventplatform.event_service.controllers;

import com.eventplatform.event_service.DTOs.APIResponse;
import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryDTO;
import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryRequest;
import com.eventplatform.event_service.services.TicketCategoryService;
import com.eventplatform.event_service.utils.EventServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/ticket-categories/")
@RequiredArgsConstructor
public class TicketCategoryController {
    private final TicketCategoryService service;

    @PostMapping("/add-category")
    public ResponseEntity<APIResponse<TicketCategoryDTO>> createCategory(@Valid @RequestBody TicketCategoryRequest seatInfo){
        TicketCategoryDTO newCategory = this.service.addCategory(seatInfo);
        APIResponse<TicketCategoryDTO> response = APIResponse.<TicketCategoryDTO>builder().success(true).data(newCategory).message(EventServiceConstants.CATEGORY_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-category")
    public ResponseEntity<APIResponse<TicketCategoryDTO>> modifyCategory(@Valid @RequestBody TicketCategoryDTO categoryInfo){
        TicketCategoryDTO updatedCategory = this.service.updateCategory(categoryInfo);
        APIResponse<TicketCategoryDTO> response = APIResponse.<TicketCategoryDTO>builder().success(true).data(updatedCategory).message(EventServiceConstants.CATEGORY_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<APIResponse<TicketCategoryDTO>> fetchCategoryById(@Valid @PathVariable("categoryId") UUID categoryId){
        TicketCategoryDTO category = this.service.getCategoryById(categoryId);
        APIResponse<TicketCategoryDTO> response = APIResponse.<TicketCategoryDTO>builder().success(true).data(category).message(EventServiceConstants.CATEGORY_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{venueId}/categories")
    public ResponseEntity<APIResponse<List<TicketCategoryDTO>>> fetchCategories(@Valid @PathVariable("venueId") UUID venueId){
        List<TicketCategoryDTO> categories = this.service.getCategories(venueId);
        APIResponse<List<TicketCategoryDTO>> response = APIResponse.<List<TicketCategoryDTO>>builder().success(true).data(categories).message(EventServiceConstants.CATEGORIES_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<APIResponse<Void>> removeCategory(@Valid @PathVariable("categoryId") UUID categoryId){
        this.service.deleteCategory(categoryId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(EventServiceConstants.CATEGORY_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
