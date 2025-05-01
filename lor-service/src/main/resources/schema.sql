-- Create schema
CREATE SCHEMA IF NOT EXISTS lor_schema;

-- LOR_REQUEST table
CREATE TABLE IF NOT EXISTS lor_schema.lor_request (
    request_id INTEGER PRIMARY KEY,
    registration_id VARCHAR(20),
    faculty_id VARCHAR(100),
    status VARCHAR(50),
    request_date DATE,
    CONSTRAINT fk_lor_alumni FOREIGN KEY (registration_id)
        REFERENCES alumni_schema.alumni(registration_id)
        ON DELETE CASCADE
);
