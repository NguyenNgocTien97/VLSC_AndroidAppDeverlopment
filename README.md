# Lab 07 – Room Database & Coroutines Flow (VLSC)

## 👤 Thông tin Sinh viên
- **Họ và tên: Nguyễn Ngọc Tiến
- **Mã số sinh viên (MSSV): 2500113793
- **Môn học:** Phát triển Ứng dụng Di động Tích hợp AI (VLSC)
- **Bài học:** Buổi 07 (Chương 2) - Lưu trữ dữ liệu cục bộ với Room Database

---

## 🚀 Chức năng Ứng dụng (VLSC_AINotes_Lab07)
- **Thêm ghi chú (Create):** Nhập tiêu đề và nội dung, tự động lưu thời gian khởi tạo.
- **Hiển thị danh sách realtime (Read):** Lắng nghe thay đổi dữ liệu từ Room Database qua `StateFlow` và cập nhật RecyclerView tức thì.
- **Xóa ghi chú (Delete):** Nhấn biểu tượng thùng rác để xóa ghi chú khỏi cơ sở dữ liệu.
- **Lưu trữ bền vững (Local Persistence):** Dữ liệu được lưu trữ an toàn trong SQLite thông qua Room ORM.

---

## 🛠️ Công nghệ Sử dụng
- **Ngôn ngữ:** Kotlin
- **Cơ sở dữ liệu:** Room Persistence Library 2.8.5
- **Trình biên dịch Annotation:** KSP (Kotlin Symbol Processing)
- **Kiến trúc:** Clean MVVM (Model - View - ViewModel - Repository)
- **Xử lý bất đồng bộ:** Coroutines Flow & StateFlow
- **Giao diện:** ViewBinding, RecyclerView + ListAdapter (DiffUtil), Material Design 3

---

## 📸 Minh chứng Thực hành (Screenshots)

### 1. Giao diện ban đầu của ứng dụng

![1giaodienapp.jpg](1giaodienapp.jpg)

---

### 2. Thêm ghi chú mới


![2themghichu.jpg](2themghichu.jpg)

---

### 3. Danh sách ghi chú sau khi thêm (Realtime Update)

![3dsachrealtime.jpg](3dsachrealtime.jpg)

---

### 4. Xóa ghi chú khỏi danh sách

![4xoaghichu.jpg](4xoaghichu.jpg)

---

