-- Setup MySQL Database for Mechanical Keyboard Management System
-- Run these commands in MySQL

-- Create database
CREATE DATABASE IF NOT EXISTS mech_keyboard_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Use the database
USE mech_keyboard_management;

-- Create component_category table
CREATE TABLE IF NOT EXISTS component_category (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE COMMENT 'Category name: Tactile Switch, Linear Switch, Case/Kit, Keycap, PCB',
    description TEXT COMMENT 'Category description'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create keyboard_part table
CREATE TABLE IF NOT EXISTS keyboard_part (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    part_name VARCHAR(150) NOT NULL COMMENT 'Part name: Holy Panda V3, Neo Ergo...',
    manufacturer VARCHAR(255) NOT NULL COMMENT 'Manufacturer name: Invyr, Gateron...',
    price DOUBLE NOT NULL COMMENT 'Price in USD',
    release_date DATE COMMENT 'Release date',
    part_image VARCHAR(500) COMMENT 'Image file name (stored in uploads/keyboard-parts/)',
    category_id BIGINT COMMENT 'Foreign key to component_category',
    in_stock BOOLEAN DEFAULT TRUE COMMENT 'Whether item is in stock',
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES component_category(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create indexes for better query performance
CREATE INDEX idx_category_name ON component_category(name);
CREATE INDEX idx_part_name ON keyboard_part(part_name);
CREATE INDEX idx_part_category ON keyboard_part(category_id);
CREATE INDEX idx_part_manufacturer ON keyboard_part(manufacturer);

-- Commands to verify setup
-- SELECT * FROM component_category;
-- SELECT * FROM keyboard_part;
-- SELECT COUNT(*) FROM component_category;
-- SELECT COUNT(*) FROM keyboard_part;

