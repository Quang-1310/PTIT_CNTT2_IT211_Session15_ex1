Thiếu quy tắc phân quyền theo Vai trò: Trong chuỗi cấu hình, hoàn toàn chưa hề khai báo bất kỳ một bộ lọc nào liên quan đến .hasRole("ADMIN") hoặc .hasAnyRole(...) dành riêng cho các đường dẫn /admin/.
Cơ chế hoạt động của .anyRequest().authenticated(): Quy tắc này là một "tấm lưới" bọc đuôi, nó chỉ kiểm tra xem request gửi lên hệ thống đã được xác thực (đăng nhập thành công) hay chưa.

Kết quả: Khi tài khoản user đăng nhập thành công, Spring Security xác nhận trạng thái của request này là authenticated = true. Khi truy cập /admin/orders, Spring Security quét từ trên xuống dưới:

Không khớp với / (permitAll).

Rơi vào trường hợp anyRequest(). Do tài khoản này đã đăng nhập (authenticated), Spring Security lập tức cho phép vượt qua, bất kể tài khoản đó đang giữ Role gì (USER, GUEST,...).