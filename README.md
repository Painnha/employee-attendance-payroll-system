# Quản Lý Lương Sản Phẩm Quần Áo PoLa

## 📋 Mô tả
Hệ thống quản lý lương sản phẩm cho xưởng may quần áo PoLa, hỗ trợ quản lý nhân viên hành chính, công nhân, chấm công và tính lương.

## 🛠️ Công nghệ sử dụng
- **Language:** Java (Swing)
- **Database:** SQL Server
- **Libraries:**
  - Apache POI (Export Excel)
  - JasperReports (Báo cáo)
  - JCalendar
  - SQL Server JDBC

## 🚀 Chức năng chính

### 1. Quản lý Nhân viên Hành chính (NVHC)
- Cập nhật thông tin nhân viên
- Chấm công theo ca làm việc
- Tính lương theo thời gian: `Lương = Lương cơ bản × Hệ số lương + Phụ cấp`
- Thống kê và báo cáo

### 2. Quản lý Công nhân
- Cập nhật thông tin công nhân
- Phân công công đoạn sản phẩm
- Chấm công theo sản phẩm/khối lượng hoàn thành
- Tính lương theo sản phẩm
- Thống kê năng suất

### 3. Quản lý Sản phẩm
- Quản lý danh mục sản phẩm
- Quản lý công đoạn sản xuất
- Quản lý đơn giá từng công đoạn
- Tính lương dựa trên số lượng hoàn thành

### 4. Hợp đồng
- Cập nhật và tìm kiếm hợp đồng

### 5. Thống kê & Báo cáo
- Thống kê nhân viên, công nhân
- Xuất báo cáo Excel
- In phiếu lương

## 📦 Cài đặt

### Yêu cầu hệ thống
- Java JDK 8 trở lên
- SQL Server 2014 trở lên
- NetBeans IDE (khuyến nghị)

### Các bước cài đặt

1. **Clone repository:**
```bash
git clone <repository-url>
```

2. **Tạo database:**
- Mở SQL Server Management Studio
- Chạy file script SQL: `src/libs/QLLuongSanPhamQuanAoPoLa.sql`

3. **Cấu hình kết nối database:**
- Mở file `src/QuanLyLuongQuanAoPoLa/ConnectSQL.java`
- Thay đổi các thông tin kết nối:
```java
private static String servername = "YOUR_SERVER_NAME\\SQLEXPRESS";
private static String username = "YOUR_USERNAME";
private static String password = "YOUR_PASSWORD";
```

4. **Build và Run:**
- Mở project trong NetBeans
- Build project (F11)
- Run project (F6)

## 📂 Cấu trúc project

```
Nhom3_PTUD/
├── src/
│   ├── QuanLyLuong/
│   │   ├── DTO/          # Data Transfer Objects
│   │   └── GUI/          # Giao diện
│   ├── QuanLyLuong_BUS/  # Business Logic
│   ├── custom/           # Custom components
│   └── main/             # Main class
├── build/                # Compiled files
├── dist/                 # Distribution files
└── README.md
```

## 📸 Screenshots

### Trang chủ / Dashboard
![Homepage](docs/images/homepage.png)

### Đăng nhập
![DangNhap](docs/images/dangnhap.png)

### Quản lý Nhân viên Hành chính
- **Cập nhật Nhân viên Hành chính**
![CapNhatNVHC](docs/images/capnhatnvhc.png)

- **Chấm công Nhân viên Hành chính**
![ChamCongNVHC](docs/images/chamcongnvhc.png)

- **Lương Nhân viên Hành chính**
![LuongNVHC](docs/images/luongnvhc.png)

### Quản lý Hợp đồng
- **Cập nhật Hợp đồng**
![CapNhatHopDong](docs/images/capnhathopdong.png)

## 👥 Nhóm phát triển
- Nhóm 3 - PTUD

## 📝 License
Mã nguồn mở cho mục đích học tập

## 🔧 Hỗ trợ
Liên hệ: [email hoặc thông tin liên hệ]
