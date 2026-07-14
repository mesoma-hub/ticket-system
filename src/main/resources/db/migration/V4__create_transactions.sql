CREATE TABLE transactions (
                              id BINARY(16) NOT NULL,
                              merchant_reference VARCHAR(255) NOT NULL,
                              advice_reference VARCHAR(255),
                              payment_reference VARCHAR(255),
                              amount DECIMAL(19,2) NOT NULL,
                              currency VARCHAR(3) NOT NULL,
                              status VARCHAR(30) NOT NULL,
                              customer_name VARCHAR(255),
                              customer_email VARCHAR(255) NOT NULL,
                              customer_phone VARCHAR(50),
                              payment_channel VARCHAR(30),
                              order_id BINARY(16) NOT NULL,
                              created_at DATETIME,
                              updated_at DATETIME,

                              CONSTRAINT pk_transactions PRIMARY KEY(id),

                              CONSTRAINT uk_transaction_merchant_ref
                                  UNIQUE(merchant_reference),

                              CONSTRAINT uk_transaction_advice_ref
                                  UNIQUE(advice_reference),

                              CONSTRAINT uk_transaction_payment_ref
                                  UNIQUE(payment_reference),

                              CONSTRAINT fk_transaction_order
                                  FOREIGN KEY(order_id)
                                      REFERENCES orders(id)
);

CREATE INDEX idx_payment_reference
    ON transactions(payment_reference);

CREATE INDEX idx_merchant_reference
    ON transactions(merchant_reference);

CREATE INDEX idx_advice_reference
    ON transactions(advice_reference);