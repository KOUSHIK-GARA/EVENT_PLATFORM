CREATE UNIQUE INDEX unique_seat_booking
ON booking_items(show_id, seat_id)
WHERE seat_id IS NOT NULL;