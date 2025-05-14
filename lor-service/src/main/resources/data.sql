
TRUNCATE TABLE lor_schema.lor_request CASCADE;

-- LoR Request Table
INSERT INTO lor_schema.lor_request (request_id, registration_id, faculty_id, status, draft_lor, rejection_remarks, final_lor, request_date)
VALUES
('1', '202012345', 'F001', 'ASSIGNED', 'Draft LOR for 202012345', NULL, NULL, '2025-04-01'),
('2', '202012345', 'F002', 'APPROVED', 'Draft LOR for 202012345', NULL, 'Final LOR for 202012345', '2025-04-03'),
('3', '202012346', 'F001', 'REJECTED', 'Draft LOR for 202012346', 'Incomplete documents', NULL, '2025-04-05'),
('4', '202012347', 'F001', 'ASSIGNED', NULL, NULL, NULL, '2025-04-07'),
('5', '202012348', 'F002', 'APPROVED', 'Draft LOR for 202012348', NULL, 'Final LOR for 202012348', '2025-04-10'),
('6', '210962001', 'F002', 'ASSIGNED', 'Draft LOR for 210962001', NULL, NULL, '2025-05-11');
