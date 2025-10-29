-- Create Database if not exists
CREATE DATABASE IF NOT EXISTS health_tracker_db;

-- Use the database
USE health_tracker_db;

-- Drop existing tables (if any)
DROP TABLE IF EXISTS reports;
DROP TABLE IF EXISTS test_results;
DROP TABLE IF EXISTS checkups;
DROP TABLE IF EXISTS users;

-- Create Users Table
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    contact_no VARCHAR(20),
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create Checkups Table
CREATE TABLE checkups (
    checkup_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    checkup_date DATE NOT NULL,
    doctor_name VARCHAR(50),
    clinic_name VARCHAR(50),
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_checkup_date (checkup_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create Test Results Table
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

-- Create Reports Table
CREATE TABLE reports (
    report_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    generated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_checkups INT DEFAULT 0,
    last_checkup_date VARCHAR(50),
    total_tests INT DEFAULT 0,
    alerts TEXT,
    summary TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_generated_date (generated_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Verify tables were created
SHOW TABLES;

-- Show table structures
DESCRIBE users;
DESCRIBE checkups;
DESCRIBE test_results;
DESCRIBE reports;

