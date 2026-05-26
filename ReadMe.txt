Scenario : User tries to make a booking for an event(cinema, sports_match, concert).


   1. Client makes a request to BookingService to make a booking

   2. BookingService makes a synchronous call to EventService (with showId,seatIds / showId,categoryId,quantity) to fetch ShowDetails(VenueType, showStatus (SCHEDULED,OPEN,SOLD_OUT,COMPLETED) Price,currencyAccepted etc)
        i. If show is unavailable (ShowStatus != OPEN) then BookingService rejects the request there itself.
        ii. If show is available (ShowStatus == OPEN) BookingService makes a synchronous call to InventoryService (with showId,seatIds (or) showId,categoryId,quantity) to create a temporary lock on the desired seats/category.

   3. If InventoryService succeeds to keep a temporary redis lock (with an expiry) it returns a boolean flag and reservationToken(in case of seats only)
        i. If flag is false (it means seats are unavailable (or) category is full) then BookingService rejects the request there itself.
        ii. If flag is true then an entry is created for booking (with status PENDING, expiryTime and reservationToken(in case of seats only)) and [bookingId,total_bill] is returned to client

   4. Client makes a request (with the obtained bookingId, paymentMode(UPI/CARD/NB)) to PaymentService to pay amount

   5. PaymentService
      i. Verifies the BookingExpiryTime, BookingStatus ( should be PENDING)and PaymentStatus(should be UN_AUTHORIZED or FAILED (if already exists)) if already succeeded it rejects the request there itself. (only one payment should be maintained for a booking).
      ii. Tries to complete the payment with configured retryCount(on failures with an exponential backoff) for every attempt an entry is maintained in payment_attempts table.
      iii. Successful attempt will get the gateway transactionId and is passed in event payload (txn_id, paymentId, timestamp, payment_status,payment_mode,version etc) to kafka (event : PAYMENT_SUCCESSFUL)
      iv. Even after the configured retryCount if PaymentService fails to make a payment then a failure event is triggered (event : PAYMENT_FAILED)

   6.BookingService
      i. If Booking expires in meanwhile; BookingService runs a scheduler (with fixed delay) which updated the DB,moves BookingStatus from PENDING to EXPIRED, and triggers a BOOKING_EXPIRED event
      ii. It subscribes to events (PAYMENT_FAILED , PAYMENT_SUCCESSFUL : idempotency check is done with outbox_id)
      iii. If PAYMENT_FAILED then BookingService moves the BookingStatus from PENDING to FAILED and triggers a BOOKING_FAILED event
      iv. If PAYMENT_SUCCESSFUL then BookingService verifies [booking.status == PENDING and booking.expires_at > now() ] and makes the final db check and updates the BookingStatus from PENDING to CONFIRMED, Ownership is recorded in booking_items table and triggers a BOOKING_CONFIRMED event
           - Here if BookingService fails (due to the conflict of seats : mostly won't happen once locked) to update the status, it triggers a BOOKING_FAILED event
      v. If user cancels the booking (client makes request to BookingService) then BookingService updates the BookingStatus from CONFIRMED to CANCELLED, Ownership is deleted in booking_items table  and triggers a BOOKING_CANCELLED event

   7. InventoryService
        i. It subscribes to events  (BOOKING_CONFIRMED , BOOKING_EXPIRED, BOOKING_CANCELLED, BOOKING_FAILED : idempotency check is done with outbox_id)
        ii. In either of the cases it removes the lock (if exists,verifies the owner of the lock and removes it) on the seats /categories and updates the projection of availability pool.
        iii. If lock removal is failed then it is handled by lock TTL or tried again by BookingService scheduler.

   8. NotificationService
           i. It subscribes to events  (BOOKING_CONFIRMED , BOOKING_CANCELLED, BOOKING_FAILED, PAYMENT_FAILED : idempotency check is done with outbox_id)
           ii. In all the cases it triggers a notification and for  BOOKING_CONFIRMED case starts the scheduler and intiates notification remainders

   9. PaymentService
          i. It subscribes to events (BOOKING_FAILED, BOOKING_CANCELLED : idempotency check is done with outbox_id)
          ii. It initiates a refund (only if PaymentStatus is Success) to the user marking PaymentStatus REFUND_INITIATED







Edge Cases :
1. Double Payment
   User tries to pay again, idempotency is checked and optimistic locking is implemented on the payment DB as version column will be maintained for each entry, will be having unique check on the bookingId as well.

2. InventoryService Consumer Lag
   TTL expires before the seat availability loop is obtained, seat becomes available temporarily, inventory may allow temporary lock again, but no other booking can be made because final check will be done at booking DB level which has a unique check on (show_id + seat_id).

3. InventoryService crashes at lock removal
    Redis lock TTL auto expiry takes care of lock removal (no issue at booking confirmation scenario); But for booking failure scenario;seat remains locked until TTL expiry.

4. Race Condition
    Booking expires and PAYMENT_SUCCESSFUL event is received at the same time, [atomic transition on Booking DB (with version)] , only one wins the race.

5. Delay in event publishing
    Events are stored in outbox tables. so that they are not lost

6. Deadlock in booking
   User A wants: A10, A11,
   User B wants: A11, A10

   A locks A10
   B locks A11.

  A tries A11 (fails)
  B tries A10 (fails)
   => DeadLock

 This scenario won't occur because at locking phase all keys (seats) are sorted



validate this and then first let's discuss and then move on to integrate kafka