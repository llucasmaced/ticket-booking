CREATE TABLE event (
    id VARCHAR(100) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    date_event TIMESTAMP NOT NULL,
    total_tickets INT NOT NULL,
    available_tickets INT NOT NULL
);
CREATE TABLE ticket (
  id VARCHAR(100) PRIMARY KEY,
  event_id VARCHAR(100) NOT NULL,
  status VARCHAR(20) NOT NULL,

  CONSTRAINT fk_ticket_event
    FOREIGN KEY (event_id)
    REFERENCES event(id)
    ON DELETE CASCADE
);
CREATE TABLE purchase(
  id SERIAL PRIMARY KEY ,
  ticket_id VARCHAR(100) NOT NULL,
  user_email VARCHAR(100) NOT NULL,
  status VARCHAR(20) NOT NULL,

  CONSTRAINT fk_purchase_ticket
    FOREIGN KEY (ticket_id)
    REFERENCES ticket(id),

  CONSTRAINT unique_ticket_purchase
    UNIQUE (ticket_id)
);