package com.eventplatform.event_service.services.Implementations;

import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryDTO;
import com.eventplatform.event_service.DTOs.TicketCategory.TicketCategoryRequest;
import com.eventplatform.event_service.exceptions.ResourceNotFoundException;
import com.eventplatform.event_service.models.TicketCategory;
import com.eventplatform.event_service.repositories.TicketCategoryRepository;
import com.eventplatform.event_service.services.TicketCategoryService;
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
public class TCImplementation implements TicketCategoryService {

    private final TicketCategoryRepository repository;
    private final ModelMapper modelMapper;
    private final Helper helper;


    @Override
    public TicketCategoryDTO addCategory(TicketCategoryRequest categoryInfo) {
        TicketCategory category = TicketCategory.builder().name(categoryInfo.getName()).price(categoryInfo.getPrice()).totalCapacity(categoryInfo.getTotalCapacity()).showId(categoryInfo.getShowId()).build();
        category.setCategoryId(UUID.randomUUID());
        this.repository.save(category);
        return this.helper.convertToCategoryDTO(this.modelMapper,category);
    }

    @Override
    public TicketCategoryDTO updateCategory(TicketCategoryDTO categoryInfo) {
        TicketCategory category = this.repository.findById(categoryInfo.getCategoryId()).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.CATEGORY_UPDATE_ERROR_MSG + " : " + EventServiceConstants.CATEGORY_NOT_FOUND));
        category.setName(categoryInfo.getName());
        category.setPrice(categoryInfo.getPrice());
        category.setTotalCapacity(categoryInfo.getTotalCapacity());
        category.setShowId(categoryInfo.getShowId());
        this.repository.save(category);
        return this.helper.convertToCategoryDTO(this.modelMapper,category);
    }

    @Override
    public TicketCategoryDTO getCategoryById(UUID categoryId) {
        TicketCategory category = this.repository.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.CATEGORY_FETCH_ERROR_MSG + " : " + EventServiceConstants.CATEGORY_NOT_FOUND));
        return this.helper.convertToCategoryDTO(this.modelMapper,category);
    }

    @Override
    public List<TicketCategoryDTO> getCategories(UUID showId) {
        List<TicketCategory> categories = this.repository.findAll().stream().filter(c -> c.getShowId().equals(showId)).toList();
        return categories.stream().map(u -> this.helper.convertToCategoryDTO(this.modelMapper,u)).collect(Collectors.toList());
    }

    @Override
    public void deleteCategory(UUID categoryId) {
        TicketCategory category = this.repository.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException(EventServiceConstants.CATEGORY_DELETE_ERROR_MSG + " : " + EventServiceConstants.CATEGORY_NOT_FOUND));
        this.repository.delete(category);
    }
}
