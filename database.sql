-- ========================================
-- DATABASE WARNET GAME CENTER
-- Untuk Tugas Akhir Pemrograman 2
-- ========================================

-- Buat database
CREATE DATABASE IF NOT EXISTS db_warnet;
USE db_warnet;

-- Tabel untuk login (user admin)
CREATE TABLE IF NOT EXISTS tbl_user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    level ENUM('admin', 'operator') DEFAULT 'operator'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel untuk member
CREATE TABLE IF NOT EXISTS tbl_member (
    id INT AUTO_INCREMENT PRIMARY KEY,
    no_member VARCHAR(20) NOT NULL UNIQUE,
    nama VARCHAR(100) NOT NULL,
    alamat TEXT,
    telepon VARCHAR(20),
    tanggal_daftar DATE NOT NULL,
    status ENUM('aktif', 'nonaktif') DEFAULT 'aktif'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel untuk paket
CREATE TABLE IF NOT EXISTS tbl_paket (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kode_paket VARCHAR(20) NOT NULL UNIQUE,
    nama_paket VARCHAR(100) NOT NULL,
    durasi INT NOT NULL COMMENT 'Durasi dalam menit',
    harga DECIMAL(10,2) NOT NULL,
    deskripsi TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel untuk sesi (transaksi penggunaan)
CREATE TABLE IF NOT EXISTS tbl_sesi (
    id INT AUTO_INCREMENT PRIMARY KEY,
    no_sesi VARCHAR(20) NOT NULL UNIQUE,
    id_member INT NOT NULL,
    kode_paket VARCHAR(20) NOT NULL,
    nama_member VARCHAR(100) NOT NULL,
    nama_paket VARCHAR(100) NOT NULL,
    durasi INT NOT NULL COMMENT 'Durasi dalam menit',
    biaya DECIMAL(10,2) NOT NULL,
    tanggal_sesi DATETIME NOT NULL,
    no_komputer VARCHAR(10),
    status ENUM('aktif', 'selesai') DEFAULT 'aktif',
    FOREIGN KEY (id_member) REFERENCES tbl_member(id) ON DELETE CASCADE,
    FOREIGN KEY (kode_paket) REFERENCES tbl_paket(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert data default untuk user admin
INSERT INTO tbl_user (username, password, nama_lengkap, level) VALUES
('admin', 'admin123', 'Administrator', 'admin'),
('operator', 'operator123', 'Operator Warnet', 'operator');

-- Insert data default untuk paket
INSERT INTO tbl_paket (kode_paket, nama_paket, durasi, harga, deskripsi) VALUES
('PKT001', 'Paket 1 Jam', 60, 5000.00, 'Paket bermain 1 jam'),
('PKT002', 'Paket 2 Jam', 120, 9000.00, 'Paket bermain 2 jam (hemat Rp 1.000)'),
('PKT003', 'Paket 3 Jam', 180, 13000.00, 'Paket bermain 3 jam (hemat Rp 2.000)'),
('PKT004', 'Paket 5 Jam', 300, 20000.00, 'Paket bermain 5 jam (hemat Rp 5.000)'),
('PKT005', 'Paket Midnight', 240, 15000.00, 'Paket khusus malam 4 jam');

-- Insert data sample untuk member
INSERT INTO tbl_member (no_member, nama, alamat, telepon, tanggal_daftar, status) VALUES
('MBR001', 'Budi Santoso', 'Jl. Merdeka No. 10', '081234567890', '2026-01-15', 'aktif'),
('MBR002', 'Siti Nurhaliza', 'Jl. Sudirman No. 25', '081234567891', '2026-02-20', 'aktif'),
('MBR003', 'Ahmad Rizki', 'Jl. Gatot Subroto No. 5', '081234567892', '2026-03-10', 'aktif');

-- Insert data sample untuk sesi
INSERT INTO tbl_sesi (no_sesi, id_member, kode_paket, nama_member, nama_paket, durasi, biaya, tanggal_sesi, no_komputer, status) VALUES
('SESI001', 1, 'PKT001', 'Budi Santoso', 'Paket 1 Jam', 60, 5000.00, '2026-06-18 10:00:00', 'PC-01', 'selesai'),
('SESI002', 2, 'PKT002', 'Siti Nurhaliza', 'Paket 2 Jam', 120, 9000.00, '2026-06-18 11:00:00', 'PC-05', 'aktif'),
('SESI003', 3, 'PKT003', 'Ahmad Rizki', 'Paket 3 Jam', 180, 13000.00, '2026-06-18 14:00:00', 'PC-10', 'aktif');

-- Query untuk melihat semua data
-- SELECT * FROM tbl_user;
-- SELECT * FROM tbl_member;
-- SELECT * FROM tbl_paket;
-- SELECT * FROM tbl_sesi;
