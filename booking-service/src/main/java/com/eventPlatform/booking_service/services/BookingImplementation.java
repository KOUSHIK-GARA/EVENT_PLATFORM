package com.eventPlatform.booking_service.services;

import com.eventPlatform.booking_service.DTOs.booking.BookingDTO;
import com.eventPlatform.booking_service.DTOs.booking.BookingRequest;
import com.eventPlatform.booking_service.DTOs.locks.InventoryLockRequest;
import com.eventPlatform.booking_service.DTOs.locks.InventoryLockResponse;
import com.eventPlatform.booking_service.DTOs.showInfo.ShowInfoResponse;
import com.eventPlatform.booking_service.enums.BookingEvents;
import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import com.eventPlatform.booking_service.exceptions.BookingFailedException;
import com.eventPlatform.booking_service.exceptions.BookingResourceNotAvailableException;
import com.eventPlatform.booking_service.exceptions.BookingResourceNotFoundException;
import com.eventPlatform.booking_service.externalClients.EventServiceClient;
import com.eventPlatform.booking_service.externalClients.InventoryServiceClient;
import com.eventPlatform.booking_service.kafkaEvents.BookingConfirmedEvent;
import com.eventPlatform.booking_service.kafkaEvents.EventEnvelope;
import com.eventPlatform.booking_service.kafkaEvents.KafkaEventManager;
import com.eventPlatform.booking_service.models.Booking;
import com.eventPlatform.booking_service.models.BookingItem;
import com.eventPlatform.booking_service.models.BookingOutbox;
import com.eventPlatform.booking_service.repositories.BookingItemRepository;
import com.eventPlatform.booking_service.repositories.BookingOutboxRepository;
import com.eventPlatform.booking_service.repositories.BookingRepository;
import com.eventPlatform.booking_service.utils.BookingServiceConstants;
import com.eventPlatform.booking_service.utils.Helper;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingImplementation  implements  BookingService{
    @Value("${booking.expiry.time_interval_in_minutes}")
    private long bookingExpiryMinutes;
    private final BookingRepository repository;
    private final BookingItemRepository bookingItemRepository;
    private final EventServiceClient eventServiceClient;
    private final InventoryServiceClient inventoryServiceClient;
    private final ModelMapper modelMapper;
    private final Helper helper;
    private final KafkaEventManager kafkaEventManager;

    @Override
    @Transactional
    public BookingDTO createBooking(BookingRequest bookingInfo) {
        ShowInfoResponse showDetails  = eventServiceClient.fetchShowInfo(bookingInfo.getShowId(),bookingInfo.getSeatIds(), bookingInfo.getCategoryId());
        this.helper.validateShowDetails(showDetails);
        return switch (showDetails.getInventoryType()) {
            case SEAT_BASED -> createSeatBooking(bookingInfo,showDetails);
            case CATEGORY_BASED -> createCategoryBooking(bookingInfo,showDetails);
        };
    }

    private BookingDTO createSeatBooking(BookingRequest request,ShowInfoResponse showDetails) {
        this.helper.validateSeatRequest(request);
        InventoryLockRequest lockRequest = this.helper.createSeatLockRequest(request,showDetails.getInventoryType());
        InventoryLockResponse reservation = this.inventoryServiceClient.reserve(lockRequest);
        if (showDetails.getInventoryType().equals(InventoryType.SEAT_BASED) && reservation.getReservationToken() == null) {
            throw new BookingResourceNotAvailableException(BookingServiceConstants.SEATS_UNAVAILABLE);
        }
        try {
            BigDecimal totalPrice = this.helper.calculateBill(showDetails.getSeatPrices());
            Booking booking = saveBooking(request, totalPrice, reservation.getReservationToken());
            List<BookingItem> items = request.getSeatIds().stream()
                    .map(seatId -> BookingItem.builder()
                            .bookingId(booking.getBookingId())
                            .showId(booking.getShowId()).seatId(seatId)
                            .quantity(1).price(showDetails.getSeatPrices().get(seatId))
                            .build())
                    .toList();
            bookingItemRepository.saveAll(items);
            return helper.convertToBookingDTO(modelMapper, booking);
        } catch (Exception e) {
            inventoryServiceClient.release(lockRequest);
            throw new BookingFailedException(BookingServiceConstants.BOOKING_CREATION_ERROR_MSG);
        }
    }

    private BookingDTO createCategoryBooking(BookingRequest request,ShowInfoResponse showDetails) {
        this.helper.validateCategoryRequest(request);
        InventoryLockRequest lockRequest = this.helper.createCategoryLockRequest(request,showDetails.getInventoryType());

        InventoryLockResponse reservation = inventoryServiceClient.reserve(lockRequest);
        if (showDetails.getInventoryType().equals(InventoryType.CATEGORY_BASED) && !reservation.getIsCategoryLocked()) {
            throw new BookingResourceNotAvailableException(BookingServiceConstants.CATEGORY_UNAVAILABLE);
        }
        try {
            BigDecimal totalPrice = showDetails.getCategoryPrice().multiply(BigDecimal.valueOf(request.getQuantity()));
            Booking booking = saveBooking(request, totalPrice, null);
            BookingItem item = BookingItem.builder()
                    .bookingId(booking.getBookingId()).showId(booking.getShowId())
                    .categoryId(request.getCategoryId()).quantity(request.getQuantity()).price(showDetails.getCategoryPrice())
                    .build();
            bookingItemRepository.save(item);
            return helper.convertToBookingDTO(modelMapper, booking);
        } catch (Exception e) {
            inventoryServiceClient.release(lockRequest);
            throw new BookingFailedException(BookingServiceConstants.BOOKING_CREATION_ERROR_MSG);
        }
    }


    private Booking saveBooking(BookingRequest request, BigDecimal totalPrice, String reservationToken) {
        Booking booking = Booking.builder()
                .currency(request.getCurrency())
                .reservationToken(reservationToken)
                .bookingStatus(BookingStatus.PENDING).showId(request.getShowId())
                .userId(request.getUserId()).totalAmount(totalPrice)
                .expiresAt(LocalDateTime.now().plusMinutes(this.bookingExpiryMinutes))
                .build();
        return repository.save(booking);
    }



    @Override
    public BookingDTO updateBooking(BookingDTO bookingInfo) {
        Booking booking = this.repository.findById(bookingInfo.getBookingId()).orElseThrow(() -> new BookingResourceNotFoundException(BookingServiceConstants.BOOKING_FETCH_ERROR_MSG + " : " + BookingServiceConstants.BOOKING_NOT_FOUND));
        booking.setBookingStatus(bookingInfo.getBookingStatus());
        booking.setTotalAmount(bookingInfo.getTotalAmount());
        this.repository.save(booking);
        return this.helper.convertToBookingDTO(this.modelMapper,booking);
    }

    @Override
    public BookingDTO getBookingById(UUID bookingId) {
        Booking booking = this.repository.findById(bookingId).orElseThrow(() -> new BookingResourceNotFoundException(BookingServiceConstants.BOOKING_FETCH_ERROR_MSG + " : " + BookingServiceConstants.BOOKING_NOT_FOUND));
        return this.helper.convertToBookingDTO(this.modelMapper,booking);
    }

    @Override
    public List<BookingDTO> getAllBookings(UUID userId, UUID showId) {
        if(userId != null){
            return getAllBookingsByUserId(userId);
        }
        if(showId != null){
            return getAllBookingsByShowId(showId);
        }
        return this.repository.findAll().stream().map(booking -> this.helper.convertToBookingDTO(this.modelMapper,booking)).collect(Collectors.toList());
    }


    private List<BookingDTO> getAllBookingsByUserId(UUID userId) {
        List<Booking> bookings = this.repository.findByUserId(userId);
        return bookings.stream().map(booking -> this.helper.convertToBookingDTO(this.modelMapper,booking)).collect(Collectors.toList());
    }

    private List<BookingDTO> getAllBookingsByShowId(UUID showId) {
        List<Booking> bookings = this.repository.findByShowId(showId);
        return bookings.stream().map(booking -> this.helper.convertToBookingDTO(this.modelMapper,booking)).collect(Collectors.toList());
    }

    @Override
    public Boolean cancelBooking(UUID bookingId) {
        Booking booking = this.repository.findById(bookingId).orElseThrow(() -> new BookingResourceNotFoundException(BookingServiceConstants.BOOKING_FETCH_ERROR_MSG + " : " + BookingServiceConstants.BOOKING_NOT_FOUND));
        this.helper.removeLocks(this.modelMapper, this.inventoryServiceClient,booking);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        this.repository.save(booking);
        try{
            this.kafkaEventManager.buildBookingCancelledEvent(booking);
        }
        catch (JsonProcessingException exception){
            //handle
        }

        return true;
    }

    @Transactional
    public void expireBookings(){
        List<Booking> expiredBookings = this.repository.findBookingStatusAndExpiresAtBefore(BookingStatus.PENDING,LocalDateTime.now());
        for(Booking booking : expiredBookings){
            if(!booking.getBookingStatus().equals(BookingStatus.PENDING)) {
                throw new IllegalStateException(BookingServiceConstants.INVALID_STATUS_TRANSITION);
            }
            this.helper.removeLocks(this.modelMapper, this.inventoryServiceClient,booking);
            booking.setBookingStatus(BookingStatus.EXPIRED);
            this.repository.save(booking);
            try{
                this.kafkaEventManager.buildBookingExpiredEvent(booking);
            }
            catch (JsonProcessingException exception){
                //handle
            }
        }
    }


    public void confirmBooking(EventEnvelope eventEnvelope){
        UUID bookingId = UUID.fromString(eventEnvelope.getAggregateId());
        Booking booking = this.repository.findById(bookingId).orElseThrow(() -> new BookingResourceNotFoundException(BookingServiceConstants.BOOKING_FETCH_ERROR_MSG + " : " + BookingServiceConstants.BOOKING_NOT_FOUND));
        boolean success = true; //final db check;
        if(success) {
            booking.setBookingStatus(BookingStatus.CONFIRMED);
            this.repository.save(booking);
            try {
                this.kafkaEventManager.buildBookingConfirmedEvent(booking);
            } catch (JsonProcessingException exception) {
                //handle
            }
        }else{
            this.rollbackBooking(eventEnvelope);
        }
    }

    public void rollbackBooking(EventEnvelope eventEnvelope){
        UUID bookingId = UUID.fromString(eventEnvelope.getAggregateId());
        Booking booking = this.repository.findById(bookingId).orElseThrow(() -> new BookingResourceNotFoundException(BookingServiceConstants.BOOKING_FETCH_ERROR_MSG + " : " + BookingServiceConstants.BOOKING_NOT_FOUND));
        booking.setBookingStatus(BookingStatus.FAILED);
        this.repository.save(booking);
        try {
            this.kafkaEventManager.buildBookingFailedEvent(booking);
        } catch (JsonProcessingException exception) {
            //handle
        }

    }






}
