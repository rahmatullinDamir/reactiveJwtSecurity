CREATE TABLE usr
(
    id       bigserial primary key,
    username VARCHAR(255),
    password VARCHAR(255),
    role     VARCHAR(255)
);