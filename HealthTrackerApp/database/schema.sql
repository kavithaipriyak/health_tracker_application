-- Health Tracker Database Schema
-- MySQL Database

-- Create Database
CREATE DATABASE IF NOT EXISTS health_tracker_db;
USE health_tracker_db;

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS test_results;
DROP TABLE IF EXISTS checkups;
DROP TABLE IF EXISTS users;

-- Users Table
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    contact_no VARCHAR(20),
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Checkups Table
CREATE TABLE checkups (
    checkup_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    checkup_date DATE NOT NULL,
    doctor_name VARCHAR(50),
    clinic_name VARCHAR(50),
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_checkup_date (checkup_date),
    CONSTRAINT chk_checkup_date CHECK (checkup_date <= CURDATE())
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Test Results Table
CREATE TABLE test_results (
    test_id INT AUTO_INCREMENT PRIMARY KEY,
    checkup_id INT NOT NULL,
    test_name VARCHAR(50) NOT NULL,
    result_value VARCHAR(50) NOT NULL,
    normal_range VARCHAR(50),
    remarks VARCHAR(100),
    FOREIGN KEY (checkup_id) REFERENCES checkups(checkup_id) ON DELETE CASCADE,
    INDEX idx_checkup_id (checkup_id),
    INDEX idx_test_name (test_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert Sample Data

-- Sample Users
INSERT INTO users (name, email, contact_no) VALUES
('John Doe', 'john.doe@email.com', '1234567890'),
('Jane Smith', 'jane.smith@email.com', '0987654321'),
('Robert Johnson', 'robert.j@email.com', '5551234567');

-- Sample Checkups
INSERT INTO checkups (user_id, checkup_date, doctor_name, clinic_name, notes) VALUES
(1, '2024-01-15', 'Dr. Sarah Williams', 'City Health Clinic', 'Regular annual checkup'),
(1, '2024-06-20', 'Dr. Sarah Williams', 'City Health Clinic', 'Follow-up checkup'),
(2, '2024-03-10', 'Dr. Michael Brown', 'Metro Hospital', 'Routine health screening'),
(3, '2024-02-05', 'Dr. Emily Davis', 'Community Health Center', 'General health assessment');

-- Sample Test Results
INSERT INTO test_results (checkup_id, test_name, result_value, normal_range, remarks) VALUES
-- Checkup 1 (John Doe - Jan 2024)
(1, 'Blood Pressure', '120/80', '90-120/60-80 mmHg', 'Normal'),
(1, 'Blood Sugar', '95 mg/dL', '70-100 mg/dL', 'Normal'),
(1, 'Cholesterol', '180 mg/dL', '<200 mg/dL', 'Normal'),
(1, 'BMI', '24.5', '18.5-24.9', 'Normal'),

-- Checkup 2 (John Doe - Jun 2024)
(2, 'Blood Pressure', '125/82', '90-120/60-80 mmHg', 'Slightly elevated'),
(2, 'Blood Sugar', '98 mg/dL', '70-100 mg/dL', 'Normal'),
(2, 'Cholesterol', '185 mg/dL', '<200 mg/dL', 'Normal'),

-- Checkup 3 (Jane Smith - Mar 2024)
(3, 'Blood Pressure', '118/78', '90-120/60-80 mmHg', 'Normal'),
(3, 'Blood Sugar', '92 mg/dL', '70-100 mg/dL', 'Normal'),
(3, 'Hemoglobin', '13.5 g/dL', '12-16 g/dL', 'Normal'),
(3, 'Thyroid (TSH)', '2.5 mIU/L', '0.4-4.0 mIU/L', 'Normal'),

-- Checkup 4 (Robert Johnson - Feb 2024)
(4, 'Blood Pressure', '130/85', '90-120/60-80 mmHg', 'High'),
(4, 'Blood Sugar', '105 mg/dL', '70-100 mg/dL', 'Slightly elevated'),
(4, 'Cholesterol', '220 mg/dL', '<200 mg/dL', 'High');

-- Display sample data
SELECT 'Users Table:' as '';
SELECT * FROM users;

SELECT 'Checkups Table:' as '';
SELECT * FROM checkups;

SELECT 'Test Results Table:' as '';
SELECT * FROM test_results;

-- Useful Queries

-- Get all checkups for a specific user
SELECT 'All checkups for user 1:' as '';
SELECT c.*, u.name as user_name 
FROM checkups c 
JOIN users u ON c.user_id = u.user_id 
WHERE c.user_id = 1 
ORDER BY c.checkup_date DESC;

-- Get all test results for a specific checkup
SELECT 'Test results for checkup 1:' as '';
SELECT * FROM test_results WHERE checkup_id = 1;

-- Get test trends for a specific user and test
SELECT 'Blood Pressure trend for user 1:' as '';
SELECT c.checkup_date, t.result_value, t.remarks 
FROM test_results t 
JOIN checkups c ON t.checkup_id = c.checkup_id 
WHERE c.user_id = 1 AND t.test_name = 'Blood Pressure' 
ORDER BY c.checkup_date;

