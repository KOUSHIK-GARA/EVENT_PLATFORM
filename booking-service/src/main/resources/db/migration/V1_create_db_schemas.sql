CREATE TABLE bookings (
    booking_id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    show_id UUID NOT NULL,
    total_amount DECIMAL(10,2),
    currency VARCHAR(10),
    status VARCHAR(50) NOT NULL,
    expires_at TIMESTAMP,
    version INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE booking_items (
    booking_item_id UUID PRIMARY KEY,
    booking_id UUID NOT NULL,
    show_id UUID NOT NULL,
    seat_id UUID,
    category_id UUID,
    quantity INT,
    price DECIMAL(10,2),

    CONSTRAINT fk_booking
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id)
);

CREATE TABLE booking_outbox (
    outbox_id VARCHAR PRIMARY KEY,
    aggregate_id VARCHAR,
    event_type VARCHAR,
    payload TEXT,
    status VARCHAR,
    created_at TIMESTAMP,
    published_at TIMESTAMP
);