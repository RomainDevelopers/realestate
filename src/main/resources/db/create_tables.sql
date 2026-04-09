CREATE TABLE IF NOT EXISTS client (
    client_id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telephone VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS apartment_building (
    building_id BIGSERIAL PRIMARY KEY,
    street VARCHAR(50) NOT NULL,
    number INTEGER NOT NULL CHECK (number >= 1),
    wing VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS apartment (
    apartment_id BIGSERIAL PRIMARY KEY,
    apartment_number INTEGER NOT NULL CHECK (apartment_number >= 1),
    entrance_number INTEGER NOT NULL CHECK (entrance_number >= 1),
    floor INTEGER NOT NULL CHECK (floor >= 1),
    rooms_count INTEGER NOT NULL CHECK (rooms_count >= 1),
    area NUMERIC(10, 2) NOT NULL CHECK (area > 1.0),
    price NUMERIC(14, 2) NOT NULL CHECK (price > 0),
    building_id BIGINT NOT NULL,
    CONSTRAINT fk_apartment_building
        FOREIGN KEY (building_id) REFERENCES apartment_building (building_id),
    CONSTRAINT uk_apartment_building_number
        UNIQUE (building_id, apartment_number)
);

CREATE TABLE IF NOT EXISTS application (
    application_id BIGSERIAL PRIMARY KEY,
    client_id BIGINT NOT NULL,
    apartment_id BIGINT NOT NULL,
    status VARCHAR(255) NOT NULL,
    preferred_viewing_at TIMESTAMP,
    comment TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_application_client
        FOREIGN KEY (client_id) REFERENCES client (client_id),
    CONSTRAINT fk_application_apartment
        FOREIGN KEY (apartment_id) REFERENCES apartment (apartment_id),
    CONSTRAINT uk_application_client_apartment
        UNIQUE (client_id, apartment_id)
);
