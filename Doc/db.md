CẤU TRÚC CƠ SỞ DỮ LIỆU CHO ỨNG DỤNG MOBILESHOP

1. Bảng Mobiles – Quản lý thông tin thiết bị di động
-----------------------------------------------------
- mobileId: varchar(10) – Khóa chính, mã thiết bị duy nhất
- description: varchar(250) – Mô tả sản phẩm, bắt buộc nhập
- price: float – Giá bán sản phẩm
- mobileName: varchar(20) – Tên thiết bị, bắt buộc nhập
- yearOfProduction: int – Năm sản xuất
- quantity: int – Số lượng tồn kho
- notSale: bit – Trạng thái bán (0: đang bán, 1: ngừng bán)

2. Bảng Users – Quản lý người dùng và phân quyền truy cập
----------------------------------------------------------
- userId: varchar(20) – Khóa chính, tên đăng nhập
- password: int – Mật khẩu, bắt buộc nhập (nên mã hóa và dùng kiểu varchar)
- fullName: varchar(50) – Họ tên đầy đủ, bắt buộc nhập
- role: int – Phân quyền (0: User, 1: Staff)

-- Kết thúc mô tả cấu trúc bảng --
