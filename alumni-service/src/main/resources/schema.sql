-- Create schema
CREATE SCHEMA IF NOT EXISTS alumni_schema;

-- ALUMNI table
CREATE TABLE IF NOT EXISTS alumni_schema.alumni (
    registration_id VARCHAR(20) PRIMARY KEY,
    date_of_birth DATE NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    learner_mail_address VARCHAR(150),
    personal_mail VARCHAR(150),
    mobile_number VARCHAR(20),
    status VARCHAR(50)
);

-- EMPLOYMENT_DETAIL table
CREATE TABLE IF NOT EXISTS alumni_schema.alumni_employment (
    id SERIAL PRIMARY KEY,
    registration_id VARCHAR(20) UNIQUE NOT NULL,
    employment_status VARCHAR(100),
    work_title VARCHAR(100),
    company_name VARCHAR(100),
    work_industry VARCHAR(100),
    work_details TEXT,
    CONSTRAINT fk_employment_alumni FOREIGN KEY (registration_id)
        REFERENCES alumni_schema.alumni(registration_id)
        ON DELETE CASCADE
);

-- SCORECARD table
CREATE TABLE IF NOT EXISTS alumni_schema.alumni_scorecard (
    id SERIAL PRIMARY KEY,
    registration_id VARCHAR(20) NOT NULL,
    scorecard_type VARCHAR(100),
    title VARCHAR(100),
    file_path VARCHAR(300),
    request_date DATE,
    CONSTRAINT fk_scorecard_alumni FOREIGN KEY (registration_id)
        REFERENCES alumni_schema.alumni(registration_id)
        ON DELETE CASCADE
);

-- UNIVERSITY table
CREATE TABLE IF NOT EXISTS alumni_schema.alumni_university (
    id SERIAL PRIMARY KEY,
    registration_id VARCHAR(20) NOT NULL,
    university_id VARCHAR(50),
    program_name VARCHAR(500),
    request_date DATE,
    CONSTRAINT fk_university_alumni FOREIGN KEY (registration_id)
        REFERENCES alumni_schema.alumni(registration_id)
        ON DELETE CASCADE
);
