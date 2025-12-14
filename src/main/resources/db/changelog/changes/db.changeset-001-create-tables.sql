CREATE TABLE addresses (
    id CHAR(36) PRIMARY KEY,
    house_number VARCHAR(10),
    street VARCHAR(255),
    city VARCHAR(100),
    country VARCHAR(100),
    post_code VARCHAR(20)
);

CREATE TABLE contacts (
    id CHAR(36) PRIMARY KEY,
    phone VARCHAR(50),
    email VARCHAR(255)
);

CREATE TABLE arrival_times (
    id CHAR(36) PRIMARY KEY,
    check_in TIME,
    check_out TIME
);

CREATE TABLE hotels (
    id CHAR(36) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    brand VARCHAR(255),
    address_id CHAR(36),
    contacts_id CHAR(36),
    arrival_time_id CHAR(36),
    CONSTRAINT fk_hotels_address FOREIGN KEY (address_id) REFERENCES addresses(id),
    CONSTRAINT fk_hotels_contacts FOREIGN KEY (contacts_id) REFERENCES contacts(id),
    CONSTRAINT fk_hotels_arrival_time FOREIGN KEY (arrival_time_id) REFERENCES arrival_times(id)
);

CREATE TABLE amenities (
    id CHAR(36) PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE hotel_amenities (
    hotel_id CHAR(36) NOT NULL,
    amenity_id CHAR(36) NOT NULL,
    PRIMARY KEY (hotel_id, amenity_id),
    CONSTRAINT fk_hotel_amenities_hotel FOREIGN KEY (hotel_id) REFERENCES hotels(id) ON DELETE CASCADE,
    CONSTRAINT fk_hotel_amenities_amenity FOREIGN KEY (amenity_id) REFERENCES amenities(id) ON DELETE CASCADE
);