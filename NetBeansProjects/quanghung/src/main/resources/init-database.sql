-- ============================================
--   DATABASE BÁN VĂN PHÒNG PHẨM - FULL SCRIPT
-- ============================================

CREATE DATABASE IF NOT EXISTS banvanphongpham 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE banvanphongpham;

-- ============================
-- 1. BẢNG NGƯỜI DÙNG
-- ============================
CREATE TABLE IF NOT EXISTS nguoi_dung (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ho_ten VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    so_dien_thoai VARCHAR(20),
    ten_dang_nhap VARCHAR(100) NOT NULL UNIQUE,
    mat_khau VARCHAR(255) NOT NULL,
    dia_chi_giao_hang TEXT,
    vai_tro VARCHAR(20) NOT NULL DEFAULT 'KHACH_HANG'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================
-- 2. BẢNG LOẠI HÀNG
-- ============================
CREATE TABLE IF NOT EXISTS loai_hang (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ten_loai VARCHAR(255) NOT NULL UNIQUE,
    mo_ta TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================
-- 3. BẢNG NHÀ SẢN XUẤT
-- ============================
CREATE TABLE IF NOT EXISTS nha_san_xuat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ten_nha_san_xuat VARCHAR(255) NOT NULL UNIQUE,
    dia_chi VARCHAR(500),
    so_dien_thoai VARCHAR(20)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================
-- 4. BẢNG SẢN PHẨM
-- ============================
CREATE TABLE IF NOT EXISTS san_pham (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ten_san_pham VARCHAR(255) NOT NULL,
    ma_san_pham VARCHAR(100) UNIQUE,
    gia DECIMAL(15,2) NOT NULL,
    hinh_anh VARCHAR(500),
    so_luong INT NOT NULL DEFAULT 0,
    mo_ta TEXT,
    loai_hang_id INT NOT NULL,
    nha_san_xuat_id INT,
    FOREIGN KEY (loai_hang_id) REFERENCES loai_hang(id),
    FOREIGN KEY (nha_san_xuat_id) REFERENCES nha_san_xuat(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================
-- 5. BẢNG ĐƠN HÀNG
-- ============================
CREATE TABLE IF NOT EXISTS don_hang (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ngay_dat DATETIME NOT NULL,
    tong_tien DECIMAL(15,2) NOT NULL,
    trang_thai VARCHAR(20) NOT NULL DEFAULT 'CHO_XAC_NHAN',
    dia_chi_giao_hang TEXT,
    nguoi_dung_id INT NOT NULL,
    FOREIGN KEY (nguoi_dung_id) REFERENCES nguoi_dung(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================
-- 6. BẢNG CHI TIẾT ĐƠN HÀNG
-- ============================
CREATE TABLE IF NOT EXISTS chi_tiet_don_hang (
    id INT AUTO_INCREMENT PRIMARY KEY,
    so_luong INT NOT NULL,
    don_gia DECIMAL(15,2) NOT NULL,
    thanh_tien DECIMAL(15,2) NOT NULL,
    don_hang_id INT NOT NULL,
    san_pham_id INT NOT NULL,
    FOREIGN KEY (don_hang_id) REFERENCES don_hang(id),
    FOREIGN KEY (san_pham_id) REFERENCES san_pham(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 7. DỮ LIỆU MẪU
-- ============================================

-- ADMIN
INSERT INTO nguoi_dung (ho_ten, email, so_dien_thoai, ten_dang_nhap, mat_khau, vai_tro)
VALUES ('Administrator', 'admin@example.com', '0123456789', 'admin', 'admin123', 'ADMIN');

-- NGƯỜI DÙNG MẪU
INSERT INTO nguoi_dung (ho_ten, email, so_dien_thoai, ten_dang_nhap, mat_khau, dia_chi_giao_hang)
VALUES
('Nguyễn Văn A', 'vana@example.com', '0912345678', 'vana', '123456', 'Hồ Chí Minh'),
('Trần Thị B', 'thib@example.com', '0923456789', 'thib', '123456', 'Hà Nội'),
('Lê Minh C', 'minhc@example.com', '0934567890', 'minhc', '123456', 'Đà Nẵng'),
('Phạm Mai D', 'maid@example.com', '0945678901', 'maid', '123456', 'Cần Thơ'),
('Hoàng Quốc E', 'quoce@example.com', '0956789012', 'quoce', '123456', 'Hải Phòng'),
('Võ Thị F', 'thif@example.com', '0967890123', 'thif', '123456', 'Huế'),
('Đặng Văn G', 'vang@example.com', '0978901234', 'vang', '123456', 'Nha Trang'),
('Bùi Kim H', 'kimh@example.com', '0989012345', 'kimh', '123456', 'Bình Dương'),
('Đỗ Văn K', 'vank@example.com', '0901234567', 'vank', '123456', 'HCM'),
('Hồ Thị L', 'thil@example.com', '0915678901', 'thil', '123456', 'Hà Nội');

-- LOẠI HÀNG
INSERT INTO loai_hang (ten_loai, mo_ta) VALUES
('Bút', 'Các loại bút viết'),
('Sổ - Tập', 'Sổ tay, vở, tập giấy'),
('Giấy', 'Giấy A4, giấy in, giấy photo'),
('Kẹp - Ghim', 'Kẹp bấm, ghim bấm, kẹp giấy'),
('Thiết bị văn phòng', 'Máy tính, máy in, máy fax'),
('Bìa – Folder', 'Bìa hồ sơ, bìa còng, folder nhựa'),
('Dụng cụ học sinh', 'Thước, compa, êke'),
('Văn phòng phẩm cao cấp', 'Các sản phẩm thương hiệu cao cấp'),
('Mực in – Toner', 'Mực in màu, đen trắng'),
('Đồ dùng bàn làm việc', 'Khay giấy, hộp bút, kéo');

-- NHÀ SẢN XUẤT
INSERT INTO nha_san_xuat (ten_nha_san_xuat, dia_chi, so_dien_thoai) VALUES
('Thiên Long', 'TP. Hồ Chí Minh', '02812345678'),
('Bến Nghé', 'TP. Hồ Chí Minh', '02823456789'),
('Văn Lang', 'Hà Nội', '02434567890'),
('Hồng Hà', 'Hà Nội', '02412345678'),
('Campus', 'Nhật Bản', '0812345678'),
('Casio', 'Nhật Bản', '0809876543'),
('Deli', 'Trung Quốc', '0834567890'),
('Thiên Long Premium', 'TPHCM', '0823456789');

-- SẢN PHẨM (40 sản phẩm)
INSERT INTO san_pham (ten_san_pham, ma_san_pham, gia, so_luong, mo_ta, hinh_anh, loai_hang_id, nha_san_xuat_id) VALUES
('Bút bi Thiên Long TL-027', 'SP001', 5000, 100, 'Bút bi xanh', '/resources/images/but-bi.jpg', 1, 1),
('Bút chì 2B', 'SP002', 3000, 150, 'Bút chì 2B', '/resources/images/but-chi.jpg', 1, 1),
('Sổ tay A5', 'SP003', 25000, 50, 'Sổ tay 200 trang', '/resources/images/so-tay.jpg', 2, 2),
('Giấy A4 Double A', 'SP004', 50000, 200, 'Giấy A4 80gsm', '/resources/images/giay-a4.jpg', 3, 3),
('Kẹp bấm 51mm', 'SP005', 15000, 80, 'Kẹp bấm kim loại', '/resources/images/kep-bam.jpg', 4, 2),
('Bút dạ quang', 'SP006', 8000, 120, 'Bút dạ quang', '/resources/images/but-da-quang.jpg', 1, 1),
('Tập học sinh 96 trang', 'SP007', 12000, 200, 'Tập 96 trang', '/resources/images/tap-hoc-sinh.jpg', 2, 2),
('Ghim bấm', 'SP008', 20000, 150, 'Ghim bấm 100 cái', '/resources/images/ghim-bam.jpg', 4, 2),
('Máy tính bỏ túi', 'SP009', 150000, 30, 'Máy tính bỏ túi Casio', '/resources/images/may-tinh.jpg', 5, 3),

('Bìa kẹp hồ sơ', 'SP010', 18000, 100, 'Bìa kẹp A4', '/resources/images/bia-kep.jpg', 2, 2),
('Bút gel Thiên Long', 'SP011', 7000, 120, 'Bút gel 0.5mm', '/resources/images/but-gel.jpg', 1, 1),
('Bút bi TL-08', 'SP012', 6000, 150, 'Bút bi TL-08', '/resources/images/but-bi-08.jpg', 1, 1),
('Bút chì 3B', 'SP013', 4000, 200, 'Bút chì 3B', '/resources/images/but-chi-3b.jpg', 1, 8),
('Bút máy học sinh', 'SP014', 15000, 80, 'Bút máy', '/resources/images/but-may.jpg', 1, 1),

('Sổ lò xo A4', 'SP015', 35000, 100, 'Sổ lò xo A4', '/resources/images/so-lo-xo.jpg', 2, 7),
('Sổ tay mini', 'SP016', 18000, 70, 'Sổ mini', '/resources/images/so-mini.jpg', 2, 2),
('Tập Campus', 'SP017', 25000, 180, 'Tập Campus', '/resources/images/tap-campus.jpg', 2, 5),

('Giấy A3 Double A', 'SP018', 95000, 90, 'Giấy A3 70gsm', '/resources/images/giay-a3.jpg', 3, 3),
('Giấy A5', 'SP019', 30000, 100, 'Giấy A5', '/resources/images/giay-a5.jpg', 3, 3),
('Giấy decal', 'SP020', 60000, 50, 'Giấy decal in màu', '/resources/images/decal.jpg', 3, 7),

('Kẹp giấy 19mm', 'SP021', 8000, 140, 'Kẹp giấy', '/resources/images/kep-19.jpg', 4, 7),
('Kẹp giấy 32mm', 'SP022', 12000, 150, 'Kẹp giấy', '/resources/images/kep-32.jpg', 4, 7),
('Ghim đầu tròn', 'SP023', 10000, 160, 'Ghim đầu tròn', '/resources/images/ghim-tron.jpg', 4, 7),

('Máy in Canon 6030', 'SP024', 2900000, 10, 'Máy in laser', '/resources/images/may-in-laser.jpg', 5, 3),
('Máy in Epson L3150', 'SP025', 5200000, 5, 'Máy in phun', '/resources/images/may-in-mau.jpg', 5, 3),
('Máy hủy tài liệu', 'SP026', 790000, 20, 'Máy hủy mini', '/resources/images/may-huy.jpg', 5, 7),
('Casio FX-580VN X', 'SP027', 890000, 40, 'Máy tính khoa học', '/resources/images/casio-580.jpg', 5, 6),
('Vinacal 570ES', 'SP028', 650000, 30, 'Máy tính Vinacal', '/resources/images/vinacal-570.jpg', 5, 7),

('Thước 20cm', 'SP029', 5000, 200, 'Thước 20cm', '/resources/images/thuoc-20.jpg', 7, 7),
('Compa Deli', 'SP030', 25000, 120, 'Compa học sinh', '/resources/images/compa.jpg', 7, 7),
('Êke 45 độ', 'SP031', 12000, 100, 'Êke 45 độ', '/resources/images/eke.jpg', 7, 7),

('Bìa còng A4', 'SP032', 35000, 90, 'Bìa còng', '/resources/images/bia-cong.jpg', 6, 4),
('Folder 12 ngăn', 'SP033', 45000, 60, 'Folder nhiều ngăn', '/resources/images/folder-12.jpg', 6, 4),
('Bìa trình ký', 'SP034', 18000, 130, 'Trình ký mica', '/resources/images/trinh-ky.jpg', 6, 4),

('Toner Canon 337', 'SP035', 320000, 40, 'Toner Canon', '/resources/images/toner-337.jpg', 9, 3),
('Mực HP 12A', 'SP036', 280000, 50, 'Mực HP', '/resources/images/toner-12a.jpg', 9, 7),
('Mực Epson 003', 'SP037', 100000, 80, 'Mực Epson 003', '/resources/images/muc-003.jpg', 9, 3),

('Kéo văn phòng', 'SP038', 15000, 140, 'Kéo 18cm', '/resources/images/keo.jpg', 10, 7),
('Hộp bút để bàn', 'SP039', 25000, 100, 'Hộp bút', '/resources/images/hop-but.jpg', 10, 7),
('Khay giấy A4', 'SP040', 50000, 80, 'Khay giấy 3 tầng', '/resources/images/khay-giay.jpg', 10, 7);

-- ĐƠN HÀNG
INSERT INTO don_hang (ngay_dat, tong_tien, trang_thai, dia_chi_giao_hang, nguoi_dung_id)
VALUES
('2025-01-05 10:23:00', 150000, 'DA_GIAO', 'Hồ Chí Minh', 2),
('2025-01-10 14:50:00', 320000, 'CHO_XAC_NHAN', 'Hà Nội', 3),
('2025-01-12 09:12:00', 78000, 'DANG_GIAO', 'Đà Nẵng', 4),
('2025-01-13 16:45:00', 220000, 'DA_GIAO', 'Cần Thơ', 5);

-- CHI TIẾT ĐƠN HÀNG
INSERT INTO chi_tiet_don_hang (so_luong, don_gia, thanh_tien, don_hang_id, san_pham_id)
VALUES
(3, 5000, 15000, 1, 1),
(1, 150000, 150000, 1, 9),

(2, 25000, 50000, 2, 3),
(2, 50000, 100000, 2, 4),
(1, 150000, 150000, 2, 9),

(2, 3000, 6000, 3, 2),
(3, 8000, 24000, 3, 6),

(1, 95000, 95000, 4, 18),
(5, 5000, 25000, 4, 29),
(2, 12000, 24000, 4, 22);
