-- Alumni Table
INSERT INTO alumni_schema.alumni (registration_id, date_of_birth, first_name, last_name, learner_mail_address, personal_mail, mobile_number, status, is_employed)
VALUES
('202012345', '2003-01-01', 'Mohan', 'Shenoy', 'mohan.shenoy@learner.manipal.edu', 'mohan.shenoy@gmail.com', '+971507397720', 'UPDATED', 'Yes'),
('202012346', '2002-12-12', 'Anjali', 'Menon', 'anjali.menon@learner.manipal.edu', 'anjali.menon@gmail.com', '+919876543210', 'NEW', 'No'),
('202012347', '2003-03-15', 'Rahul', 'Verma', 'rahul.verma@learner.manipal.edu', 'rahul.v@gmail.com', '+919876543211', 'UPDATED', 'Yes'),
('202012348', '2001-06-20', 'Sneha', 'Kumar', 'sneha.kumar@learner.manipal.edu', 'sneha.k@gmail.com', '+919876543212', 'NEW', 'No'),
('202012349', '2000-09-05', 'Aditya', 'Sharma', 'aditya.sharma@learner.manipal.edu', 'aditya.sh@gmail.com', '+919876543213', 'UPDATED', 'Yes');

-- EmploymentDetail Table
INSERT INTO alumni_schema.employment_detail (registration_id, employment_status, work_title, company_name, work_industry, work_details)
VALUES
('202012345', 'Employed', 'Software Engineer', 'Google', 'Tech', NULL),
('202012347', 'Self-employed', NULL, NULL, NULL, 'Running freelance web development agency'),
('202012349', 'Employed', 'Data Analyst', 'Deloitte', 'Consulting', NULL),
('202012346', 'Unemployed', NULL, NULL, NULL, NULL),
('202012348', 'Employed', 'Marketing Intern', 'Zomato', 'FoodTech', NULL);

---- Scorecard Table
--INSERT INTO alumni_schema.scorecard (registration_id, title, file_path)
--VALUES
--('202012345', 'TOEFL Score', '/files/202012345/toefl.pdf'),
--('202012345', 'IELTS Score', '/files/202012345/ielts.pdf'),
--('202012346', 'GRE Score', '/files/202012346/gre.pdf'),
--('202012347', 'GMAT Score', '/files/202012347/gmat.pdf'),
--('202012348', 'SAT Score', '/files/202012348/sat.pdf');

-- University Table
INSERT INTO alumni_schema.university (registration_id, university_id, program_name)
VALUES
('202012345', 'U001', 'MS in Computer Science'),
('202012345', 'U002', 'MS in AI'),
('202012346', 'U003', 'MBA'),
('202012347', 'U004', 'MS in Data Science'),
('202012349', 'U005', 'MSc in Finance');
