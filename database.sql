CREATE DATABASE IF NOT EXISTS monitoring_pengiriman;
USE monitoring_pengiriman;

DROP TABLE IF EXISTS pembayaran;
DROP TABLE IF EXISTS tracking_pengiriman;
DROP TABLE IF EXISTS pengiriman;
DROP TABLE IF EXISTS kurir;

CREATE TABLE kurir (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_kurir VARCHAR(100) NOT NULL,
    no_hp VARCHAR(20) NOT NULL,
    wilayah VARCHAR(100) NOT NULL,
    status_kurir VARCHAR(30) NOT NULL
);

CREATE TABLE pengiriman (
    id INT AUTO_INCREMENT PRIMARY KEY,
    no_resi VARCHAR(50) NOT NULL UNIQUE,
    nama_pengirim VARCHAR(100) NOT NULL,
    nama_penerima VARCHAR(100) NOT NULL,
    alamat_tujuan TEXT NOT NULL,
    nama_barang VARCHAR(100) NOT NULL,
    berat_kg DOUBLE NOT NULL,
    jarak_km INT NOT NULL,
    tanggal_kirim DATE NOT NULL,
    jenis_pengiriman VARCHAR(20) NOT NULL,
    estimasi_hari INT NOT NULL,
    status_pengiriman VARCHAR(30) NOT NULL,
    kurir_id INT NULL,
    CONSTRAINT fk_pengiriman_kurir
        FOREIGN KEY (kurir_id) REFERENCES kurir(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE tracking_pengiriman (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pengiriman_id INT NOT NULL,
    tanggal_update DATETIME NOT NULL,
    lokasi VARCHAR(100) NOT NULL,
    status VARCHAR(50) NOT NULL,
    keterangan TEXT,
    CONSTRAINT fk_tracking_pengiriman
        FOREIGN KEY (pengiriman_id) REFERENCES pengiriman(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE pembayaran (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pengiriman_id INT NOT NULL,
    tanggal_pembayaran DATE NOT NULL,
    metode_pembayaran VARCHAR(50) NOT NULL,
    total_bayar DOUBLE NOT NULL,
    status_pembayaran VARCHAR(50) NOT NULL,
    keterangan TEXT,
    CONSTRAINT fk_pembayaran_pengiriman
        FOREIGN KEY (pengiriman_id) REFERENCES pengiriman(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

INSERT INTO kurir (nama_kurir, no_hp, wilayah, status_kurir) VALUES
('Andi Pratama', '081234567890', 'Bandung', 'Aktif'),
('Siti Rahma', '082233445566', 'Jakarta', 'Sedang Mengantar'),
('Budi Santoso', '083344556677', 'Bekasi', 'Aktif');

INSERT INTO pengiriman
(no_resi, nama_pengirim, nama_penerima, alamat_tujuan, nama_barang, berat_kg, jarak_km, tanggal_kirim, jenis_pengiriman, estimasi_hari, status_pengiriman, kurir_id)
VALUES
('RESI001', 'Hafid', 'Dimas', 'Jl. Telekomunikasi No. 1', 'Dokumen', 1.2, 120, '2026-06-26', 'Reguler', 3, 'Diproses', 1),
('RESI002', 'Karina', 'Aldan', 'Jl. Sukapura No. 10', 'Paket Elektronik', 2.5, 550, '2026-06-26', 'Express', 1, 'Dalam Perjalanan', 2);

INSERT INTO tracking_pengiriman (pengiriman_id, tanggal_update, lokasi, status, keterangan) VALUES
(1, '2026-06-26 08:00:00', 'Gudang Bandung', 'Diproses', 'Paket diterima di gudang.'),
(2, '2026-06-26 09:30:00', 'Gerbang Tol Pasteur', 'Dalam Perjalanan', 'Paket sedang dikirim oleh kurir.');

INSERT INTO pembayaran (pengiriman_id, tanggal_pembayaran, metode_pembayaran, total_bayar, status_pembayaran, keterangan) VALUES
(1, '2026-06-26', 'QRIS', 25000, 'Lunas', 'Pembayaran diterima.'),
(2, '2026-06-26', 'Transfer Bank', 55000, 'Menunggu Konfirmasi', 'Menunggu validasi admin.');
