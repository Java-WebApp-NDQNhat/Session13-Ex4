Phần 1 - Phân tích: So sánh HQL và Native Query. Tại sao HQL lại giúp mã nguồn an toàn 
hơn khi cấu hình Database thay đổi?

- HQL: Lam fviejec với entity class và thuộc tính, linh hoạt cao (đổi tên bảng trong db, giữ nguyên
mapping), độc lập với csdl, tự dịch sang sql riêng từng db và hỗ trợ tham số hóa cho bảo mật

- Native SQL: làm việc trực tiếp với bảng và cột, nếu đổi tên trong db cần sửa lại trong code java
, cú pháp khác nhau với từng loại db, cần tự tham số hóa để bảo mật


- HQL truy vấn dựa trên Class Name và Field Nam trong code Java để ánh xạ những tên này sang tên 
bảng/cột thực tế trong Database nênan toàn, còn  Native SQL phải tìm và sửa tất cả các câu lệnh SQL cứng trong code khi tên bảng thay đổi 