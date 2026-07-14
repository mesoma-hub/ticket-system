CREATE TABLE events
(
    id           BINARY(16)    NOT NULL,
    title        VARCHAR(255)  NOT NULL,
    description  VARCHAR(5000) NOT NULL,
    venue        VARCHAR(255)  NOT NULL,
    start_time   DATETIME      NULL,
    end_time     DATETIME      NULL,
    price        DECIMAL(19,2) NOT NULL,
    capacity     BIGINT        NOT NULL,
    tickets_sold BIGINT        NOT NULL DEFAULT 0,
    status       VARCHAR(30)   NOT NULL,
    created_at   DATETIME      NULL,
    updated_at   DATETIME      NULL,

    CONSTRAINT pk_events PRIMARY KEY (id)
);

CREATE INDEX idx_events_status
    ON events(status);

CREATE INDEX idx_events_start_time
    ON events(start_time);
