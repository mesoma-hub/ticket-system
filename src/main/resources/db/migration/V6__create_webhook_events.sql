CREATE TABLE webhook_events (
                                id BINARY(16) NOT NULL,
                                transaction_id BINARY(16),
                                payload VARCHAR(10000) NOT NULL,
                                status VARCHAR(30),
                                received_at DATETIME,
                                processed_at DATETIME,

                                CONSTRAINT pk_webhook_events PRIMARY KEY(id),

                                CONSTRAINT fk_webhook_transaction
                                    FOREIGN KEY(transaction_id)
                                        REFERENCES transactions(id)
);
