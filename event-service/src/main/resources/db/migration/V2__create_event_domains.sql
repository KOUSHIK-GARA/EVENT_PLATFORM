CREATE TABLE venues(
    venue_id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    address TEXT,
    venue_type VARCHAR(50) DEFAULT 'CINEMA'
);

CREATE TABLE shows(
 show_id UUID PRIMARY KEY,
 event_id UUID NOT NULL,
 venue_id UUID NOT NULL,
 start_time TIMESTAMP NOT NULL,
 end_time TIMESTAMP NOT NULL,
 status VARCHAR(50),
 created_at TIMESTAMP DEFAULT NOW(),
 updated_at TIMESTAMP DEFAULT NOW(),
  CONSTRAINT fk_show_event FOREIGN KEY(event_id) REFERENCES events(event_id),
  CONSTRAINT fk_show_venue FOREIGN KEY(venue_id) REFERENCES venues(venue_id)
);

CREATE TABLE sections(
    section_id UUID PRIMARY KEY,
    venue_id UUID NOT NULL,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT fk_section_venue FOREIGN KEY(venue_id) REFERENCES venues(venue_id),
    CONSTRAINT uq_section_name_per_venue UNIQUE(venue_id, name)
);

CREATE TABLE seats(
  seat_id UUID PRIMARY KEY,
  section_id UUID NOT NULL,
  row_number INT,
  seat_number INT,
  CONSTRAINT fk_seat_section FOREIGN KEY(section_id) REFERENCES sections(section_id),
  CONSTRAINT uq_seat_coordinates UNIQUE(section_id, row_number, seat_number)
);

CREATE TABLE ticket_categories(
    category_id UUID PRIMARY KEY,
    show_id UUID NOT NULL,
    name VARCHAR(100) NOT NULL,
    total_capacity INT NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    CONSTRAINT fk_category_show FOREIGN KEY(show_id) REFERENCES shows(show_id),
    CONSTRAINT uq_category_name_per_venue UNIQUE(show_id, name)
);