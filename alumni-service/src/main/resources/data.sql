TRUNCATE TABLE alumni_schema.alumni CASCADE;
TRUNCATE TABLE alumni_schema.alumni_employment CASCADE;
TRUNCATE TABLE alumni_schema.alumni_scorecard CASCADE;
TRUNCATE TABLE alumni_schema.alumni_university CASCADE;

-- Alumni Table
INSERT INTO alumni_schema.alumni (registration_id, date_of_birth, first_name, last_name, learner_mail_address, personal_mail, mobile_number, status)
VALUES
('202012345', '2003-01-01', 'Mohan', 'Shenoy', 'mohan.shenoy@learner.manipal.edu', 'mohan.shenoy@gmail.com', '+971507397720', 'UPDATED'),
('202012346', '2002-12-12', 'Anjali', 'Menon', 'anjali.menon@learner.manipal.edu', 'anjali.menon@gmail.com', '+919876543210', NULL),
('202012347', '2003-03-15', 'Rahul', 'Verma', 'rahul.verma@learner.manipal.edu', 'rahul.v@gmail.com', '+919876543211', 'UPDATED'),
('202012348', '2001-06-20', 'Sneha', 'Kumar', 'sneha.kumar@learner.manipal.edu', 'sneha.k@gmail.com', '+919876543212', NULL),
('202012349', '2000-09-05', 'Aditya', 'Sharma', 'aditya.sharma@learner.manipal.edu', 'aditya.sh@gmail.com', '+919876543213', 'UPDATED'),
('210962001', '2002-08-15', 'Adam', 'A', 'suresh.pai@learner.manipal.edu', 'suresh.pai@gmail.com', '+919812345678', NULL);

-- EmploymentDetail Table
INSERT INTO alumni_schema.alumni_employment (registration_id, employment_status, work_title, company_name, work_industry, work_details)
VALUES
('202012345', 'Employed', 'Software Engineer', 'Google', 'Tech', NULL),
('202012347', 'Self-employed', NULL, NULL, NULL, 'Running freelance web development agency'),
('202012349', 'Employed', 'Data Analyst', 'Deloitte', 'Consulting', NULL),
('202012346', 'Unemployed', NULL, NULL, NULL, NULL),
('202012348', 'Employed', 'Marketing Intern', 'Zomato', 'FoodTech', NULL),
('210962001', 'Employed', 'Research Assistant', 'Manipal University', 'Education', 'Assisting in research projects');

-- Scorecard Table
INSERT INTO alumni_schema.alumni_scorecard (registration_id, scorecard_type, title, file_path, request_date)
VALUES
('202012345', 'GRE', 'TOEFL Score', '/files/202012345/toefl.pdf', '2024-01-10'),
('202012345', 'GATE', 'IELTS Score', '/files/202012345/ielts.pdf', '2024-02-10'),
('202012346', 'CAT', 'GRE Score', '/files/202012346/gre.pdf', '2024-03-15'),
('202012347', 'CAT', 'GMAT Score', '/files/202012347/gmat.pdf', '2024-04-20'),
('202012348', 'GATE', 'SAT Score', '/files/202012348/sat.pdf', '2024-05-12'),
('210962001', 'GRE', 'GATE Score', '/files/210962001/gate.pdf', '2025-03-01');

-- University Table
INSERT INTO alumni_schema.alumni_university (registration_id, university_id, program_name, request_date)
VALUES
('202012345', 'UNI001', 'MS in Computer Science', '2023-08-01'),
('202012345', 'UNI002', 'MS in AI', '2023-09-01'),
('202012346', 'UNI003', 'MBA', '2023-07-15'),
('202012347', 'UNI004', 'MS in Data Science', '2023-10-10'),
('202012349', 'UNI005', 'MSc in Finance', '2023-11-05'),
('210962001', 'UNI006', 'PhD in Robotics', '2025-01-10');
