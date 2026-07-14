CREATE TABLE orders (
                        id BINARY(16) NOT NULL,
                        order_reference VARCHAR(255) NOT NULL,
                        user_id BINARY(16) NOT NULL,
                        event_id BINARY(16) NOT NULL,
                        amount DECIMAL(19,2),
                        quantity BIGINT,
                        status VARCHAR(30),
                        created_at DATETIME,
                        updated_at DATETIME,

                        CONSTRAINT pk_orders PRIMARY KEY(id),
                        CONSTRAINT uk_order_reference UNIQUE(order_reference),

                        CONSTRAINT fk_order_user
                            FOREIGN KEY(user_id)
                                REFERENCES users(id),

                        CONSTRAINT fk_order_event
                            FOREIGN KEY(event_id)
                                REFERENCES events(id)
);

CREATE INDEX idx_order_reference
    ON orders(order_reference);