CREATE TABLE author
(
    id         UUID PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    surname    VARCHAR(255) NOT NULL,
    birth_date DATE
);

CREATE TABLE book
(
    id        UUID PRIMARY KEY,
    name      VARCHAR(255) NOT NULL,
    author_id UUID         NOT NULL,
    book_year INT,

    CONSTRAINT fk_book_author
        FOREIGN KEY (author_id)
            REFERENCES author (id)
);
