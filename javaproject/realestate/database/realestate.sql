-- قاعدة بيانات نظام إدارة العقارات
CREATE DATABASE IF NOT EXISTS realestate;
USE realestate;


CREATE TABLE IF NOT EXISTS customers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    national_id VARCHAR(20),
    address VARCHAR(200),
    phone VARCHAR(20),
    email VARCHAR(100)
);


CREATE TABLE IF NOT EXISTS owners (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    national_id VARCHAR(20),
    phone VARCHAR(20),
    address VARCHAR(200),
    bank_account VARCHAR(50)
);


CREATE TABLE IF NOT EXISTS properties (
    id INT AUTO_INCREMENT PRIMARY KEY,
    owner_name VARCHAR(100),
    type VARCHAR(50),
    address VARCHAR(200),
    price DECIMAL(10,2),
    status VARCHAR(20)
);



CREATE TABLE IF NOT EXISTS contracts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100),
    owner_name VARCHAR(100),
    property_address VARCHAR(200),
    duration INT,
    monthly_rent DECIMAL(10,2),
    start_date DATE
);