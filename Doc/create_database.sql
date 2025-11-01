-- ------------------------------------------------------------
-- Script tạo cơ sở dữ liệu MobileShop cho ứng dụng MobileShop
-- Dựa trên mô tả trong db.md
-- ------------------------------------------------------------

-- 1. Tạo database (nếu chưa tồn tại)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'MobileShop')
BEGIN
    CREATE DATABASE MobileShop;
END;
GO

USE MobileShop;
GO

-- 2. Tạo bảng Mobiles
IF OBJECT_ID(N'dbo.Mobiles', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Mobiles (
        mobileId        VARCHAR(10)    NOT NULL PRIMARY KEY,
        description     VARCHAR(250)  NOT NULL,
        price           FLOAT         NULL,
        mobileName      VARCHAR(20)   NOT NULL,
        yearOfProduction INT          NULL,
        quantity        INT           NULL CHECK (quantity >= 0),
        notSale         BIT           NOT NULL DEFAULT (0)
    );
END;
GO

-- 3. Tạo bảng Users
IF OBJECT_ID(N'dbo.Users', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Users (
        userId   VARCHAR(20)   NOT NULL PRIMARY KEY,
        password VARCHAR(100)  NOT NULL, -- nên mã hoá mật khẩu
        fullName VARCHAR(50)   NOT NULL,
        role     INT           NOT NULL CHECK (role IN (0,1))
    );
END;
GO

-- ------------------------------------------------------------
-- Kết thúc script
-- ------------------------------------------------------------
