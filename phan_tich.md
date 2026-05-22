# Phân tích bài toán chặn hành động bằng ngoại lệ

Trong bài toán này, hệ thống sử dụng AOP để kiểm tra quyền trước khi gọi các phương thức thêm dữ liệu, cụ thể là các phương thức có tên bắt đầu bằng `add*`.

Tuy nhiên, vấn đề hiện tại là trong `@Before Advice`, chương trình chỉ dùng:

```java
System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");