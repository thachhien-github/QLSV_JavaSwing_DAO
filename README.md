# QLSV Swing DAO

Ứng dụng Java Swing CRUD SinhVien sử dụng JDBC (DAO) kết nối SQL Server.

## Yêu cầu
- JDK 11+
- Maven 3+
- SQL Server (bật TCP/IP, port 1433)

## Cách chạy
1. Mở `setup.sql` và chạy trên SSMS để tạo DB + bảng mẫu.
2. Sửa `src/main/resources/db.properties` cho đúng user/password và thông số SQL Server.
3. Trong thư mục dự án, chạy:
   ```bash
   mvn clean package
   mvn exec:java
   ```

Hoặc chạy `view.Main` từ IDE (IntelliJ/Eclipse/NetBeans).
