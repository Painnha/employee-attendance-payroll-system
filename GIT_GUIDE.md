# 🚀 Hướng Dẫn Upload Project Java Lên GitHub

## BƯỚC 1: Cài đặt Git (nếu chưa có)
1. Tải Git từ: https://git-scm.com/download/win
2. Cài đặt và khởi động lại máy

## BƯỚC 2: Tạo Repository trên GitHub

1. Đăng nhập vào GitHub: https://github.com
2. Click nút **"New"** hoặc **"Create repository"**
3. Điền thông tin:
   - **Repository name:** `QuanLyLuongQuanAoPoLa` (hoặc tên bạn muốn)
   - **Description:** Quản lý lương sản phẩm quần áo
   - Chọn **Public** hoặc **Private**
   - **KHÔNG** chọn "Add a README file" (vì đã có sẵn)
   - **KHÔNG** chọn "Add .gitignore" (đã có sẵn)
4. Click **"Create repository"**

## BƯỚC 3: Mở Command Prompt hoặc PowerShell

1. Mở Windows Terminal hoặc CMD/PowerShell
2. Di chuyển đến thư mục project:
```bash
cd "E:\OldLaptop\Old\lienquan\Nhom3_PTUD (1)\Nhom3_PTUD"
```

## BƯỚC 4: Khởi tạo Git và Commit files

### 4.1. Khởi tạo Git repository
```bash
git init
```

### 4.2. Thêm tất cả files vào staging
```bash
git add .
```

### 4.3. Commit files
```bash
git commit -m "Initial commit: Quản lý lương sản phẩm quần áo PoLa"
```

## BƯỚC 5: Kết nối với GitHub và Upload

### 5.1. Thêm remote repository
Lấy URL từ GitHub (ví dụ: https://github.com/username/repository.git)
```bash
git remote add origin https://github.com/USERNAME/REPOSITORY.git
```
*Thay USERNAME và REPOSITORY bằng thông tin của bạn*

### 5.2. Set branch main
```bash
git branch -M main
```

### 5.3. Upload lên GitHub
```bash
git push -u origin main
```

**Lưu ý:** Lần đầu tiên sẽ yêu cầu đăng nhập GitHub:
- Username: Tên tài khoản GitHub
- Password: Sử dụng Personal Access Token (không dùng mật khẩu GitHub)
  
#### Cách tạo Personal Access Token:
1. GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Generate new token → Chọn quyền `repo`
3. Copy token và dùng làm password

## BƯỚC 6: Kiểm tra trên GitHub

Mở trình duyệt và vào repository vừa tạo, bạn sẽ thấy code đã được upload thành công!

---

## 🔄 Cập nhật code lên GitHub (lần sau)

Mỗi khi thay đổi code và muốn cập nhật lên GitHub:

```bash
# 1. Xem các file đã thay đổi
git status

# 2. Thêm các file thay đổi
git add .

# 3. Commit với message mô tả
git commit -m "Fix bug hoặc mô tả thay đổi"

# 4. Push lên GitHub
git push
```

---

## 📝 Lệnh Git thông dụng

```bash
# Xem trạng thái
git status

# Xem lịch sử commit
git log

# Xem các thay đổi
git diff

# Tạo branch mới
git checkout -b feature/new-feature

# Xem các branch
git branch

# Xóa file khỏi Git (nhưng giữ lại local)
git rm --cached filename

# Undo commit (chưa push)
git reset --soft HEAD~1
```

---

## ⚠️ Lưu ý quan trọng

1. **KHÔNG commit các file:**
   - `build/` folder (đã có trong .gitignore)
   - `dist/` folder (đã có trong .gitignore)
   - File `.class` (đã có trong .gitignore)
   - Thông tin database nhạy cảm

2. **Nên commit thường xuyên** với message rõ ràng

3. **Đọc kỹ README.md** trước khi push code lên

4. **Pull trước khi Push** nếu làm việc nhóm:
```bash
git pull origin main
git push origin main
```

---

## 🆘 Xử lý lỗi thường gặp

### Lỗi: "fatal: not a git repository"
**Giải pháp:** Đảm bảo đang ở đúng thư mục project và đã chạy `git init`

### Lỗi: "rejected - non-fast-forward"
**Giải pháp:** 
```bash
git pull origin main --rebase
git push origin main
```

### Lỗi: "Authentication failed"
**Giải pháp:** Sử dụng Personal Access Token thay vì password

### Muốn xóa toàn bộ và bắt đầu lại
```bash
rm -rf .git
git init
git add .
git commit -m "Fresh start"
git push origin main --force
```

---

## 🎉 Xong! Chúc bạn thành công!

Nếu gặp vấn đề, hãy đọc lại hướng dẫn hoặc tìm kiếm trên Google với từ khóa lỗi!
