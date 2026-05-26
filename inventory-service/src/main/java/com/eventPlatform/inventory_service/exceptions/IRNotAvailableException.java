package com.eventPlatform.inventory_service.exceptions;

public class IRNotAvailableException extends RuntimeException{
    public IRNotAvailableException(String message){
        super(message);
    }
}
