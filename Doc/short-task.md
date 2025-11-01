Function 04 for Staff : Update a device

1. **Tạo DAO method** `updateDevice(Mobile m)`:
   - Viết câu SQL `UPDATE Mobile SET mobileName = ?, description = ?, price = ?, quantity = ?, yearOfProduction = ?, notSale = ? WHERE mobileId = ?`
   - Sử dụng `PreparedStatement` để cập nhật tất cả thông tin thiết bị
   - Trả về `true` nếu cập nhật thành công, `false` nếu có lỗi hoặc không có dòng nào bị ảnh hưởng

2. **Tạo DAO method** `findMobileById(int mobileId)`:
   - Viết câu SQL `SELECT * FROM Mobile WHERE mobileId = ?`
   - Trả về một đối tượng `Mobile` nếu tìm thấy, `null` nếu không có

3. **Tạo servlet/controller** `UpdateDeviceController`:
   - **Trường hợp 1 (GET):** Nhận tham số `mobileId` từ request
     - Validate `mobileId` có tồn tại và là số hợp lệ không
     - Gọi `MobileDAO.findMobileById(mobileId)` để lấy thông tin thiết bị
     - Đặt thiết bị vào `request.setAttribute("mobile", m)`
     - Forward đến `updateDevice.jsp` để hiển thị form
   
   - **Trường hợp 2 (POST):** Nhận tất cả thông tin từ form (mobileId, mobileName, description, price, quantity, yearOfProduction, notSale)
     - Validate tất cả dữ liệu đầu vào (không rỗng, kiểu dữ liệu đúng)
     - Tạo đối tượng `Mobile` từ dữ liệu nhận được
     - Gọi `MobileDAO.updateDevice(m)` để cập nhật
     - Nếu thành công: đặt message "Cập nhật thành công", forward về `DashboardController`
     - Nếu có lỗi: đặt error "Có lỗi xảy ra khi cập nhật", forward về `DashboardController`

4. **Cập nhật routing**:
   - Thêm mapping trong `web.xml`: `<servlet-class>Controller.UpdateDeviceController</servlet-class>`
   - URL pattern: `/UpdateDeviceController`
   - Thêm case `"update"` vào `MainController` để forward tới `/UpdateDeviceController`

5. **Tạo trang JSP** `updateDevice.jsp`:
   - Hiển thị form với các trường: mobileName, description, price, quantity, yearOfProduction, notSale (checkbox)
   - Điền sẵn giá trị hiện tại của thiết bị vào các input
   - Button "Cập nhật" gọi POST về `MainController?action=update`
   - Ẩn trường `mobileId` dưới dạng hidden input
   - Thêm các validation HTML5 (required, min, max, pattern...)

6. **Cập nhật giao diện** `dashboard.jsp`:
   - Thêm nút "Sửa" bên cạnh nút "Xóa" trong cột "Thao tác"
   - Nút Sửa gọi GET: `MainController?action=update&mobileId=${m.mobileId}`

7. **Hiển thị thông báo**:
   - Sử dụng lại cơ chế hiển thị message thành công/lỗi trong `dashboard.jsp`
   - Kiểm tra attribute `message` và `error` từ request

8. **Kiểm thử**:
   - Click "Sửa" một thiết bị → form hiển thị đúng thông tin hiện tại
   - Sửa một vài trường và nhấn "Cập nhật" → thiết bị được cập nhật trong database
   - Query database để kiểm tra: `SELECT * FROM Mobile WHERE mobileId = ?` → các trường đã thay đổi
   - Kiểm tra validation: để trống các trường bắt buộc → hiển thị lỗi
   - Kiểm tra with invalid data: nhập số âm cho price, quantity → validate và báo lỗi
