CREATE TABLE payment_attempts (
                                  id BINARY(16) NOT NULL,
                                  transaction_id BINARY(16) NOT NULL,
                                  attempt_number INT NOT NULL,
                                  channel VARCHAR(30),
                                  status VARCHAR(30),
                                  request_payload LONGTEXT,
                                  response_payload LONGTEXT,
                                  created_at DATETIME,

                                  CONSTRAINT pk_payment_attempts PRIMARY KEY(id),

                                  CONSTRAINT fk_attempt_transaction
                                      FOREIGN KEY(transaction_id)
                                          REFERENCES transactions(id)
);
