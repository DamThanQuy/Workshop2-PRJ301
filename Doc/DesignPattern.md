# Khung Design Pattern cho Workshop‑2

## 1. Mô hình MVC2 (Model‑View‑Controller)
- **Model**: JavaBean / DAO thực hiện truy cập DB (SQL Server).
- **View**: JSP, JSTL, EL hiển thị dữ liệu.
- **Controller**: Servlet chịu trách nhiệm nhận request, gọi Model, chuyển dữ liệu cho View.

## 2. Các Design Pattern liên quan đến Controller
### 2.1 Front Controller
- **Mô tả**: Một servlet duy nhất (ví dụ `MainController` hoặc `DispatcherServlet`) nhận mọi request, dựa vào tham số `action` (hoặc URL pattern) để **dispatch** tới các servlet/handler khác hoặc JSP.
- **Ưu điểm**
  - Tập trung xử lý chung: kiểm tra đăng nhập, phân quyền, validation, logging, mã hoá mật khẩu.
  - Dễ thay đổi luồng điều hướng – chỉ sửa `switch`/`if‑else` trong một file.
  - Phù hợp với dự án **MVC2** được dạy trong các workshop Java Web.
- **Nhược điểm**
  - Khi số lượng action tăng mạnh, `MainController` có thể trở nên cồng kềnh.
  - Cần quản lý tốt các hằng số `action` để tránh lỗi.
- **Khi nào dùng**
  - Ứng dụng vừa‑nhỏ, các chức năng chia sẻ nhiều logic chung (login, role, validation).
  - Yêu cầu một điểm vào duy nhất để thực hiện các bước tiền xử lý.

### 2.2 Page Controller (Multiple Controllers)
- **Mô tả**: Mỗi URL (hoặc mỗi chức năng) có một servlet riêng, ví dụ `LoginController`, `SearchDeviceController`, `CreateDeviceController`, …
- **Ưu điểm**
  - Mỗi controller chịu trách nhiệm một chức năng, mã nguồn rõ ràng, dễ bảo trì.
  - Khi dự án lớn, thêm/sửa một chức năng không ảnh hưởng tới các controller khác.
- **Nhược điểm**
  - Các bước chung (login, role, validation) phải lặp lại hoặc được tách ra thành Filter/BaseController.
  - Cấu hình `web.xml` hoặc annotation có thể trở nên dài.
- **Khi nào dùng**
  - Ứng dụng có **nhiều** chức năng độc lập, ít phần chung.
  - Muốn mỗi developer làm việc trên một servlet riêng mà không gây xung đột.

## 3. Đề xuất cho Workshop‑2
- **Sử dụng Front Controller** làm `MainController` để:
  1. Kiểm tra đăng nhập và phân quyền Staff/User.
  2. Validate dữ liệu đầu vào (id, price, range, …).
  3. Dispatch tới các servlet con:
     - `LoginController`
     - `SearchDeviceController` (Staff)
     - `CreateDeviceController` (Staff)
     - `UpdateDeviceController` (Staff)
     - `DeleteDeviceController` (Staff)
     - `SearchByPriceController` (User)
     - `CartController` (User – add, view, update, remove)
- **Nếu dự án mở rộng** (hơn 20‑30 action) có thể chuyển sang Page Controller + một Filter để thực hiện các bước chung.

## 4. Cấu trúc thư mục đề xuất
```
src/main/java/com/example/mobileshop/controller/
│   MainController.java          // Front Controller
│   LoginController.java
│   SearchDeviceController.java
│   CreateDeviceController.java
│   UpdateDeviceController.java
│   DeleteDeviceController.java
│   SearchByPriceController.java
│   CartController.java
│   ...
```

---
*File này được tạo để làm khung tham khảo cho việc lựa chọn và áp dụng Design Pattern trong dự án Workshop‑2.*
