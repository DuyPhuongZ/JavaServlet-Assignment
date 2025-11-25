USE master;
GO

IF EXISTS (SELECT name FROM sys.databases WHERE name = N'UserManagement')
BEGIN
    ALTER DATABASE UserManagement SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE UserManagement;
END
GO

CREATE DATABASE UserManagement;
GO

USE UserManagement;
GO

CREATE TABLE dbo.tblUsers (
    userID nvarchar(50) NOT NULL,
    fullName nvarchar(50) NULL,
    password nvarchar(50) NULL,
    roleID nvarchar(50) NULL,
    status bit NULL,
    CONSTRAINT PK_tblUsers PRIMARY KEY CLUSTERED (userID ASC)
);
GO

CREATE TABLE dbo.tblProduct (
    pID VARCHAR(50) PRIMARY KEY NOT NULL,
    name NVARCHAR(200) NOT NULL,
    price DECIMAL(10, 2),
    quantity INT
);
GO

CREATE TABLE dbo.tblOrder (
    orderID VARCHAR(50) PRIMARY KEY NOT NULL,
    userID NVARCHAR(50) NOT NULL,
    date DATE,
    total DECIMAL(10, 2),
    FOREIGN KEY (userID) REFERENCES dbo.tblUsers(userID)
);
GO

CREATE TABLE dbo.tblOrderDetail (
    orderID VARCHAR(50),
    pID VARCHAR(50),
    price DECIMAL(10, 2),
    quantity INT,
    PRIMARY KEY (orderID, pID),
    FOREIGN KEY (orderID) REFERENCES dbo.tblOrder(orderID),
    FOREIGN KEY (pID) REFERENCES dbo.tblProduct(pID)
);
GO

INSERT INTO dbo.tblUsers (userID, fullName, password, roleID, status) VALUES
(N'admin', N'Toi la admin', N'1', N'AD', 1),
(N'Hoadnt', N'Hoa Doan', N'1', N'US', 1),
(N'SE130363', N'Ngo Ha Tri Bao', N'1', N'AD', 1),
(N'SE140103', N'Phuoc Ha', N'1', N'US', 1),
(N'SE140119', N'Trai Nguyen', N'1', N'AD', 1),
(N'SE140130', N'Tam Tran', N'1', N'AD', 1),
(N'SE140201', N'PHAM HOANG TU', N'1', N'AD', 1),
(N'SE140969', N'Nguyen Gia Tin', N'123', N'US', 1),
(N'SE150443', N'LE MINH KHOA', N'1', N'US', 1);
GO

INSERT INTO dbo.tblProduct (pID, name, price, quantity) VALUES
('P001', N'Hảo Hảo Spicy', 10, 100),
('P002', N'Omachi Khoai Tây', 8, 100),
('P003', N'Cung Đình Gà', 12, 100),
('P004', N'Mì Ly Tôm', 7, 100),
('P005', N'3 Miền Bò', 9, 100),
('P006',  N'Mì Hảo Hảo Bò Hầm',         11, 100),
('P007',  N'Mì Omachi Tôm Chua Cay',     12, 100),
('P008',  N'Mì Cung Đình Lẩu Thái',      13, 100),
('P009',  N'Mì Ly Bò Hầm',               9,  100),
('P010',  N'Mì 3 Miền Tôm Hấp',          10, 100),
('P011',  N'Mì Gấu Đỏ Đặc Biệt',         14, 100),
('P012',  N'Mì Vifon Lẩu Thái',          11, 100),
('P013',  N'Mì Vifon Tôm Chua',          10, 100),
('P014',  N'Mì Acecook Cà Ri',           9,  100),
('P015',  N'Mì Acecook Sate',            12, 100),
('P016',  N'Mì Miwon Chay',              8,  100),
('P017',  N'Mì Miwon Xá Xíu',            9,  100),
('P018',  N'Mì Hảo Hảo Kim Chi',         10, 100),
('P019',  N'Mì Omachi Vị Nhật Bản',      13, 100),
('P020',  N'Mì Đệ Nhất Xào Hành',        12, 100),
('P021',  N'Mì Đệ Nhất Hải Sản',         14, 100),
('P022',  N'Mì Lẩu Cua Hảo Hảo',         11, 100),
('P023',  N'Mì Hảo Hảo Ốc Hương',        13, 100),
('P024',  N'Mì Cung Đình Đặc Sản',       12, 100),
('P025',  N'Mì Lẩu Mắm Vifon',           10, 100),
('P026',  N'Mì Lẩu Kim Chi Vifon',       11, 100),
('P027',  N'Mì Omachi Nhật Bản',         13, 100),
('P028',  N'Mì Gấu Đỏ Tôm Hùm',          15, 100),
('P029',  N'Mì Gấu Đỏ Xào Cay',          12, 100),
('P030',  N'Mì Acecook Đệ Nhất',         11, 100),
('P031',  N'Mì Miwon Kim Chi',           9,  100),
('P032',  N'Mì 3 Miền Chay',             8,  100),
('P033',  N'Mì 3 Miền Sườn Heo',         10, 100),
('P034',  N'Mì Hảo Hảo Muối Tôm',        11, 100),
('P035',  N'Mì Hảo Hảo Ớt Khói',         10, 100),
('P036',  N'Mì Omachi Muối Ớt',          9,  100),
('P037',  N'Mì Omachi BBQ',              12, 100),
('P038',  N'Mì Acecook Laksa',           13, 100),
('P039',  N'Mì Acecook Tom Yum',         14, 100),
('P040',  N'Mì Vifon Bắc Thảo',          11, 100),
('P041',  N'Mì Vifon Hương Vị Việt',     12, 100),
('P042',  N'Mì Cung Đình Sa Tế',         13, 100),
('P043',  N'Mì Cung Đình Xào Trứng',     10, 100),
('P044',  N'Mì Đệ Nhất Trứng Muối',      11, 100),
('P045',  N'Mì Đệ Nhất BBQ',             12, 100),
('P046',  N'Mì Miwon Bò Viên',           9,  100),
('P047',  N'Mì Miwon Gà Rán',            10, 100),
('P048',  N'Mì Gấu Đỏ Truyền Thống',     11, 100),
('P049',  N'Mì Gấu Đỏ Chả Cá',           12, 100),
('P050',  N'Mì Hảo Hảo Bít Tết',         15, 100),
('P051',  N'Mì 3 Miền Gà Bóc',           11, 100),
('P052',  N'Mì 3 Miền Vị Phở',           10, 100),
('P053',  N'Mì Omachi Vị Bún Bò',        12, 100),
('P054',  N'Mì Acecook Vị Phô Mai',      13, 100),
('P055',  N'Mì Vifon Chay Đặc Biệt',     11, 100),
('P056',  N'Mì Omachi Cá Hồi Nauy',        16, 100),
('P057',  N'Mì Hảo Hảo Chua Cay Siêu Đậm', 12, 100),
('P058',  N'Mì Vifon Bún Riêu',            11, 100),
('P059',  N'Mì Cung Đình Bò Kho',          13, 100),
('P060',  N'Mì 3 Miền Ngũ Vị',             10, 100),
('P061',  N'Mì Acecook Bò Hầm Tiêu',       14, 100),
('P062',  N'Mì Miwon Cà Chua Trứng',        9, 100),
('P063',  N'Mì Gấu Đỏ Lẩu Thái Đặc Biệt',  15, 100),
('P064',  N'Mì Đệ Nhất Sườn Non',          13, 100),
('P065',  N'Mì Omachi Bò Sốt Vang',        12, 100),
('P066',  N'Mì Hảo Hảo Vị Xá Xíu',          11, 100),
('P067',  N'Mì Omachi Vị Lẩu Bắc',          13, 100),
('P068',  N'Mì Vifon Gà Tiêu Đen',          10, 100),
('P069',  N'Mì Cung Đình Nấm Hương',        12, 100),
('P070',  N'Mì 3 Miền Tôm Tỏi',             9,  100),
('P071',  N'Mì Acecook Chay Tinh Khiết',    14, 100),
('P072',  N'Mì Miwon Lẩu Nấm Chay',         10, 100),
('P073',  N'Mì Gấu Đỏ Hương Vị Gà',         11, 100),
('P074',  N'Mì Đệ Nhất Tôm Khô',            13, 100),
('P075',  N'Mì Omachi Bò Kho Cay',          12, 100),
('P076',  N'Mì Hảo Hảo Vị Lẩu Mắm',         11, 100),
('P077',  N'Mì Vifon Sườn Ram Mặn',         12, 100),
('P078',  N'Mì Cung Đình Vị Gà Xé',         13, 100),
('P079',  N'Mì 3 Miền Lẩu Sa Tế',           10, 100),
('P080',  N'Mì Acecook Ngũ Hành',           14, 100),
('P081',  N'Mì Miwon Vị Nấm Tuyết',          9, 100),
('P082',  N'Mì Gấu Đỏ Hải Sản Cay',         15, 100),
('P083',  N'Mì Đệ Nhất Chả Cá Thác Lác',    13, 100),
('P084',  N'Mì Omachi Lẩu Chua Bắp Bò',     12, 100),
('P085',  N'Mì Vifon Vịt Quay',             11, 100),
('P086',  N'Mì Hảo Hảo Tôm Khô Ớt',         12, 100),
('P087',  N'Mì Cung Đình Trứng Muối Tôm',   13, 100),
('P088',  N'Mì 3 Miền Tôm Rang',            10, 100),
('P089',  N'Mì Acecook Gà Tiềm Nấm',        14, 100),
('P090',  N'Mì Miwon Cá Cơm Sa Tế',         11, 100),
('P091',  N'Mì Gấu Đỏ Lẩu Mì Chua Cay',     13, 100),
('P092',  N'Mì Đệ Nhất Vịt Nướng',          14, 100),
('P093',  N'Mì Omachi Cà Ri Nhật',          13, 100),
('P094',  N'Mì Vifon Lẩu Ếch',              12, 100),
('P095',  N'Mì Hảo Hảo Tôm Xiêm',           11, 100),
('P096',  N'Mì Cung Đình Phở Khô',          12, 100),
('P097',  N'Mì 3 Miền Lẩu Gà Lá É',         10, 100),
('P098',  N'Mì Acecook Lẩu Hong Kong',      14, 100),
('P099',  N'Mì Miwon Gà Cay Hàn Quốc',      13, 100);
GO
