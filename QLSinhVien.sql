-- Tạo DB + bảng + seed
IF DB_ID('QLSinhVien') IS NULL
BEGIN
    CREATE DATABASE QLSinhVien;
END
GO
USE QLSinhVien;
GO
IF OBJECT_ID('dbo.SinhVien', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.SinhVien (
        id INT IDENTITY(1,1) PRIMARY KEY,
        ten NVARCHAR(100) NOT NULL,
        tuoi INT NOT NULL,
        gioiTinh NVARCHAR(10) NOT NULL
    );
    INSERT INTO dbo.SinhVien(ten, tuoi, gioiTinh) VALUES
    (N'Nguyễn Văn A', 20, N'Nam'),
    (N'Trần Thị B', 21, N'Nữ');
END
GO
