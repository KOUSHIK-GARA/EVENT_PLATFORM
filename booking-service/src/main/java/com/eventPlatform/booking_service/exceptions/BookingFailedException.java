package com.eventPlatform.booking_service.exceptions;

public class BookingFailedException extends RuntimeException{
    public BookingFailedException(String message){
        super(message);
    }

}
