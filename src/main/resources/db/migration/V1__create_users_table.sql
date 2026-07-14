CREATE TABLE users
(
    id         BINARY(16)   NOT NULL,
    first_name VARCHAR(255) NULL,
    last_name  VARCHAR(255) NULL,
    email      VARCHAR(255) NOT NULL,
    phone      VARCHAR(255) NULL,
    password   VARCHAR(255) NOT NULL,
    role       VARCHAR(30)  NULL,
    enabled    BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at DATETIME    NULL,
    updated_at DATETIME    NULL,

    CONSTRAINT pk_users PRIMARY KEY (id),
    CONSTRAINT uk_user_email UNIQUE (email)
);

CREATE INDEX idx_user_email
    ON users(email);
