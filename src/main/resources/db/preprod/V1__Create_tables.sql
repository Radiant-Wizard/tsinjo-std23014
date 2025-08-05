CREATE TABLE IF NOT EXISTS donor (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS beneficiary (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS payment (
    id VARCHAR(255) PRIMARY KEY,
    amount VARCHAR(255),
    creation_date TIMESTAMP,
    status VARCHAR(255),
    psp_payment_id VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS donation (
    id SERIAL PRIMARY KEY,
    amount VARCHAR(255),
    date TIMESTAMP,
    donor_id INT REFERENCES donor(id),
    payment_id VARCHAR(255) REFERENCES payment(id)
);

CREATE TABLE IF NOT EXISTS help (
    id SERIAL PRIMARY KEY,
    amount VARCHAR(255),
    date TIMESTAMP,
    description TEXT,
    beneficiary_id INT REFERENCES beneficiary(id),
    payment_id VARCHAR(255) REFERENCES payment(id)
);
