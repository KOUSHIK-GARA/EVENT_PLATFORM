package com.eventplatform.event_service.services;



import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryDTO;
import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryRequest;

import java.util.List;
import java.util.UUID;

public interface TicketCategoryService {
    public TicketCategoryDTO addCategory(TicketCategoryRequest eventDetails);
    public TicketCategoryDTO updateCategory(TicketCategoryDTO updatedEventDetails);
    public TicketCategoryDTO getCategoryById(UUID categoryId);
    public List<TicketCategoryDTO> getCategories(UUID venueId);
    public void deleteCategory (UUID categoryId);
}