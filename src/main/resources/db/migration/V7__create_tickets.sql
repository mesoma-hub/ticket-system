CREATE TABLE tickets (
                         id BINARY(16) NOT NULL,

                         ticket_number VARCHAR(255) NOT NULL,

                         qr_code_payload VARCHAR(500),

                         user_id BINARY(16) NOT NULL,

                         event_id BINARY(16) NOT NULL,

                         order_id BINARY(16) NOT NULL,

                         status VARCHAR(30),

                         issued_at DATETIME,

                         checked_in_at DATETIME,

                         CONSTRAINT pk_tickets PRIMARY KEY(id),

                         CONSTRAINT uk_ticket_number
                             UNIQUE(ticket_number),

                         CONSTRAINT fk_ticket_user
                             FOREIGN KEY(user_id)
                                 REFERENCES users(id),

                         CONSTRAINT fk_ticket_event
                             FOREIGN KEY(event_id)
                                 REFERENCES events(id),

                         CONSTRAINT fk_ticket_order
                             FOREIGN KEY(order_id)
                                 REFERENCES orders(id)
);

CREATE INDEX idx_ticket_number
    ON tickets(ticket_number);