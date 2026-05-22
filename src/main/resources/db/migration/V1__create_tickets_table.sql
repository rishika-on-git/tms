CREATE TABLE tickets
(
    id          BIGSERIAL PRIMARY KEY,

    ticket_key  VARCHAR(50)  NOT NULL UNIQUE,

    title       VARCHAR(255) NOT NULL,

    description TEXT,

    status      VARCHAR(50),

    priority    VARCHAR(50),

    assignee    VARCHAR(255),

    created_at  TIMESTAMP,

    updated_at  TIMESTAMP
);


