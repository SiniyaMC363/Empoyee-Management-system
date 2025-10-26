-- Insert Departments
INSERT INTO departments (id, name, creation_date) VALUES 
(1, 'Human Resources', CURRENT_TIMESTAMP),
(2, 'Information Technology', CURRENT_TIMESTAMP),
(3, 'Finance', CURRENT_TIMESTAMP),
(4, 'Marketing', CURRENT_TIMESTAMP),
(5, 'Operations', CURRENT_TIMESTAMP);

-- Insert Employees (First create some employees without managers)
INSERT INTO employees (id, name, date_of_birth, salary, department_id, address, role, joining_date, yearly_bonus_percentage) VALUES 
(1, 'John Smith', '1980-05-15', 80000.00, 1, '123 Main St', 'HR Manager', '2020-01-15', 15.00),
(2, 'Sarah Johnson', '1985-08-22', 95000.00, 2, '456 Tech Ave', 'IT Director', '2019-03-10', 20.00),
(3, 'Michael Brown', '1978-12-10', 90000.00, 3, '789 Finance Rd', 'Finance Head', '2018-06-20', 18.00);

-- Update departments with department heads
UPDATE departments SET department_head_id = 1 WHERE id = 1;
UPDATE departments SET department_head_id = 2 WHERE id = 2;
UPDATE departments SET department_head_id = 3 WHERE id = 3;

-- Insert more employees with reporting managers
INSERT INTO employees (name, date_of_birth, salary, department_id, address, role, joining_date, yearly_bonus_percentage, reporting_manager_id) VALUES 
('Emily Davis', '1990-03-25', 60000.00, 1, '234 HR Lane', 'HR Specialist', '2021-02-15', 10.00, 1),
('David Wilson', '1988-07-30', 75000.00, 2, '567 Tech Blvd', 'Senior Developer', '2020-08-10', 12.00, 2),
('Lisa Anderson', '1992-11-05', 55000.00, 2, '890 Code St', 'Junior Developer', '2022-01-20', 8.00, 2),
('Robert Miller', '1987-04-18', 70000.00, 3, '321 Finance Way', 'Senior Accountant', '2019-09-05', 11.00, 3),
('Jennifer Lee', '1991-09-12', 58000.00, 1, '432 HR Ave', 'Recruitment Specialist', '2021-06-30', 9.00, 1),
('James Taylor', '1986-06-08', 82000.00, 2, '654 Software Rd', 'Team Lead', '2020-03-15', 14.00, 2),
('Amanda White', '1993-02-14', 52000.00, 3, '765 Accounts St', 'Junior Accountant', '2022-04-10', 7.00, 3),
('Christopher Harris', '1984-10-30', 88000.00, 4, '876 Market St', 'Marketing Manager', '2019-11-20', 16.00, NULL),
('Jessica Martin', '1989-01-22', 62000.00, 4, '987 Brand Ave', 'Marketing Specialist', '2021-08-05', 10.00, 11),
('Daniel Thompson', '1983-12-05', 78000.00, 5, '135 Ops Lane', 'Operations Manager', '2020-05-12', 13.00, NULL),
('Michelle Garcia', '1990-07-19', 59000.00, 5, '246 Process St', 'Operations Coordinator', '2022-02-28', 8.00, 14),
('Kevin Robinson', '1987-03-08', 71000.00, 2, '357 Dev Road', 'DevOps Engineer', '2021-04-15', 11.00, 2),
('Rachel Clark', '1992-08-25', 54000.00, 1, '468 Talent Way', 'Training Coordinator', '2022-07-20', 7.00, 1),
('Thomas Lewis', '1985-05-14', 68000.00, 3, '579 Audit Rd', 'Internal Auditor', '2020-10-05', 10.00, 3),
('Stephanie Walker', '1991-12-03', 56000.00, 4, '680 Campaign St', 'Digital Marketer', '2021-09-12', 8.00, 11),
('Brian Hall', '1988-09-17', 73000.00, 2, '791 System Ave', 'Database Administrator', '2020-12-08', 12.00, 2),
('Nicole King', '1993-04-29', 51000.00, 5, '802 Supply Rd', 'Logistics Coordinator', '2022-05-25', 6.00, 14),
('Matthew Scott', '1986-11-11', 69000.00, 3, '913 Tax Lane', 'Tax Specialist', '2021-03-18', 10.00, 3),
('Olivia Green', '1990-06-07', 57000.00, 1, '124 Benefits St', 'Benefits Administrator', '2022-08-14', 8.00, 1),
('Andrew Adams', '1987-02-21', 74000.00, 2, '235 Network Rd', 'Network Engineer', '2021-11-30', 11.00, 2);