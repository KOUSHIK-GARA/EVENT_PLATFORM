package com.eventPlatform.inventory_service.exceptions;


public class LockFailureException extends RuntimeException {
    public LockFailureException(String message){
        super(message);
    }
}
