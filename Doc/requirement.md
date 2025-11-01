Function 01: Login 
Function 02 for Staff : Search device id or name (no case-senstive)
Function 03 for Staff : Delete  a device 
Function 04 for Staff : Update a device
Function 05 for Staff : Create  a device
Function 06 for User : Search device with price in range [min, max]
Function 07 for User : Create  a mobile to cart
Function 08 for User : View (1), update(0.5), remove(0.5) item in cart

=====
Môn PRJ301 - đại học FPT
WORKSHOP 02 – MOBILESHOP WEB APPLICATION
----------------------------------------

1. Mục tiêu:
- Xây dựng ứng dụng Java Web theo mô hình MVC2 (Model-View-Controller)
- Sử dụng JSP, JSTL, EL, JavaBean, Servlet và JDBC để thao tác với cơ sở dữ liệu SQL Server
- Thực hiện các chức năng CRUD cho thiết bị di động
- Thiết kế giao diện web tùy ý

2. Cơ sở dữ liệu:
- Sử dụng SQL Server
- Bảng chính:
  a) Mobiles:
     - id (INT, PK), name (NVARCHAR), price (FLOAT), description (NVARCHAR), quantity (INT), notSale (BIT)
  b) Users:
     - username (NVARCHAR, PK), password (NVARCHAR), role (NVARCHAR: 'Staff' hoặc 'User')

3. Chức năng hệ thống:

Function 01: Login
- Cho phép đăng nhập với tài khoản Staff hoặc User

Function 02 (Staff): Search device by ID or name (không phân biệt chữ hoa/thường)

Function 03 (Staff): Delete thiết bị khỏi hệ thống

Function 04 (Staff): Update thông tin thiết bị (giá, mô tả, số lượng, trạng thái bán)

Function 05 (Staff): Create thiết bị mới vào cơ sở dữ liệu

Function 06 (User): Search thiết bị theo khoảng giá [min, max]

Function 07 (User): Thêm thiết bị vào giỏ hàng

Function 08 (User): 
- View giỏ hàng (hiển thị tổng tiền)
- Update số lượng sản phẩm trong giỏ
- Remove sản phẩm khỏi giỏ

4. Yêu cầu bổ sung:
- Kiểm tra dữ liệu đầu vào (validate)
- Mã hóa mật khẩu người dùng
- Tối ưu tìm kiếm bằng chỉ mục
- Phân quyền rõ ràng giữa Staff và User

-- Kết thúc yêu cầu Workshop 02 --
