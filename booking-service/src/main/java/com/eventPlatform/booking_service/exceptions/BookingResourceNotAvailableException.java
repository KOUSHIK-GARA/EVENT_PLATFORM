package com.eventPlatform.booking_service.exceptions;

public class BookingResourceNotAvailableException extends RuntimeException{
    public BookingResourceNotAvailableException(String message){
        super(message);
    }
}
