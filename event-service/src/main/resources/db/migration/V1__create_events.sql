CREATE TABLE events(
  event_id UUID PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  event_type VARCHAR(50) NOT NULL,
  description TEXT,
  duration INT,
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
);