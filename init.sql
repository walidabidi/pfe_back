-- ============================================================
-- Initialisation de la base assurance_db
-- ============================================================
CREATE DATABASE IF NOT EXISTS assurance_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE assurance_db;

-- Roles initiaux (requis avant tout login)
INSERT IGNORE INTO role (id, name) VALUES (1, 'User'), (2, 'Admin');
