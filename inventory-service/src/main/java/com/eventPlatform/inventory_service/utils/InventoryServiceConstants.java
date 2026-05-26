package com.eventPlatform.inventory_service.utils;

public class InventoryServiceConstants {
    public static final String CAPTURED_SEAT_LOCK = "Captured seats successfully" ;
    public static final String RELEASED_SEAT_LOCK = "Released seats successfully";
    public static final String CAPTURED_CATEGORY_LOCK = "Captured category successfully" ;
    public static final String RELEASED_CATEGORY_LOCK = "Released category successfully";
    public static final String SEATS_NOT_AVAILABLE = "Requested seats are already booked";
    public static final String CATEGORY_CAPACITY_FULL = "Requested category is full";

    public static final String SEAT_LOCK_RELEASE_ERROR = "Error in releasing seat lock";
    public static final String SEAT_LOCK_RESERVE_ERROR = "Error in setting  seat lock";
}
