CREATE DATABASE IF NOT EXISTS smartride;

USE smartride;

CREATE TABLE customer (

    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(100) UNIQUE NOT NULL,

    phone VARCHAR(15),

    password VARCHAR(100) NOT NULL
);

CREATE TABLE driver (

    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    name VARCHAR(100),

    phone VARCHAR(15),

    vehicle_no VARCHAR(30),

    rating DOUBLE,

    available BOOLEAN,

    current_location VARCHAR(100)
);

CREATE TABLE ride (

    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    customer_id BIGINT,

    driver_id BIGINT,

    pickup VARCHAR(200),

    destination VARCHAR(200),

    distance DOUBLE,

    fare DOUBLE,

    status VARCHAR(50),

    ride_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);