CREATE TABLE users
(
    id         INTEGER primary key AUTO_INCREMENT,
    name       varchar(255) not null,
    email      varchar(255) unique not null ,
    password   varchar(255) not null,
    role       varchar(50)  not null,
    created_at timestamp    not null,
    updated_at timestamp    not null
);