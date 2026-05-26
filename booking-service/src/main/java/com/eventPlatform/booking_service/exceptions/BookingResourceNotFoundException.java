package com.eventPlatform.booking_service.exceptions;

public class BookingResourceNotFoundException extends RuntimeException{
    public BookingResourceNotFoundException(String message){
        super(message);
    }
}
