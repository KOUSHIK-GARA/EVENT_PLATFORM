package com.eventPlatform.inventory_service.exceptions;

public class IRNotFoundException extends RuntimeException {
    public IRNotFoundException(String message){
        super(message);
    }
}
