CREATE TABLE payments (
    payment_id UUID PRIMARY KEY,
    booking_id UUID NOT NULL,
    amount DECIMAL(10,2),
    payment_mode VARCHAR(50),
    payment_status VARCHAR(50),
    gateway_transaction_id VARCHAR(255),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
    CONSTRAINT uq_payment_per_booking UNIQUE (booking_id)
);

CREATE TABLE payment_attempts (
    attempt_id UUID PRIMARY KEY,
    payment_id UUID,
    status VARCHAR(50),
    response_code VARCHAR(50),
    created_at TIMESTAMP
);