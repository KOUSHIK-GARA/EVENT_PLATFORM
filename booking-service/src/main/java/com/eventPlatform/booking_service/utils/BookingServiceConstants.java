package com.eventPlatform.booking_service.utils;

public class BookingServiceConstants {

    // Create
    public static final String BOOKING_CREATED_MSG = "Booking created successfully";
    public static final String BOOKING_CREATION_ERROR_MSG = "Error in Booking creation";

    // Update
    public static final String BOOKING_UPDATED_MSG = "Booking updated successfully";
    public static final String BOOKING_UPDATE_ERROR_MSG = "Error in Booking update";

    // Fetch Single
    public static final String BOOKING_FETCHED_MSG = "Booking fetched successfully";
    public static final String BOOKING_FETCH_ERROR_MSG = "Error fetching Booking";

    // Fetch All
    public static final String BOOKINGS_FETCHED_MSG = "Bookings fetched successfully";
    public static final String BOOKINGS_FETCH_ERROR_MSG = "Error fetching bookings";

    // Delete
    public static final String BOOKING_DELETED_MSG = "Booking deleted successfully";
    public static final String BOOKING_DELETE_ERROR_MSG = "Error deleting Booking";
    public static final String BOOKING_NOT_FOUND = "Booking not Found";
    public static final String SEATS_UNAVAILABLE =  "Requested Seats are unavailable";
    public static final String CATEGORY_UNAVAILABLE = "Requested Category capacity is full";
    public static final String INVALID_SEATS = "SeatIds cannot be empty";
    public static final String INVALID_REQUEST = "Booking cannot have both seat based and category based inventory";
    public static final String INVALID_CATEGORY = "Invalid category Id or quantity";

    // Create
    public static final String BOOKING_ITEM_CREATED_MSG = "Booking item created successfully";
    public static final String BOOKING_ITEM_CREATION_ERROR_MSG = "Error in Booking item creation";

    // Update
    public static final String BOOKING_ITEM_UPDATED_MSG = "Booking item updated successfully";
    public static final String BOOKING_ITEM_UPDATE_ERROR_MSG = "Error in Booking item update";

    // Fetch Single
    public static final String BOOKING_ITEM_FETCHED_MSG = "Booking  item fetched successfully";
    public static final String BOOKING_ITEM_FETCH_ERROR_MSG = "Error item fetching Booking";

    // Fetch All
    public static final String BOOKING_ITEMS_FETCHED_MSG = "Booking items fetched successfully";
    public static final String BOOKING_ITEMS_FETCH_ERROR_MSG = "Error fetching booking items";

    // Delete
    public static final String BOOKING_ITEM_DELETED_MSG = "Booking item deleted successfully";
    public static final String BOOKING_ITEM_DELETE_ERROR_MSG = "Error deleting Booking item";
    public static final String BOOKING_ITEM_NOT_FOUND = "Booking item not Found";
    public static final String  INVALID_STATUS_TRANSITION = "Invalid booking status transition";

    public static final String BOOKING_CANCELED_MSG = "Booking cancelled successfully";
    public static final String INVALID_SHOW_DETAILS = "Invalid show requested";

    public static class Endpoints {
        public static final String FETCH_SHOW_DETAILS_ENDPOINT = "api/v1/shows/show-info";
        public static final String RESERVE_CATEGORY_ENDPOINT = "api/v1/inventory/reserve-category";
        public static final String RELEASE_CATEGORY_ENDPOINT = "api/v1/inventory/release-category";
        public static final String RESERVE_SEAT_ENDPOINT = "api/v1/inventory/reserve-seats";
        public static final String RELEASE_SEAT_ENDPOINT = "api/v1/inventory/release-seats";

    }
}
