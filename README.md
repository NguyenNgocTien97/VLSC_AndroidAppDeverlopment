# Lab 06 – RESTful API & Retrofit (VLSC)

## 👤 Thông tin Sinh viên

- **Họ và tên**: Nguyễn Ngọc Tiến
- **Mã số sinh viên (MSSV)**: 2500113793
- **Môn học**: Phát triển Ứng dụng Di động Tích hợp AI (VLSC)
- **Bài học**: Buổi 08 (Chương 2) - RESTful API & Retrofit

---

## 🚀 Chức năng Ứng dụng (Lab6_Retrofit_API_2500113793)

- **Hiển thị danh sách sản phẩm (Read List)**: Kết nối FakeStoreAPI lấy danh sách sản phẩm và hiển thị lên RecyclerView theo giao diện CardView.
- **Xem chi tiết sản phẩm (Read Detail - Bài tập mở rộng)**: Nhấn vào sản phẩm bất kỳ để chuyển sang `DetailActivity`, truyền `product.id` và gọi endpoint `@GET("products/{id}")` với annotation `@Path("id")` để hiển thị thêm mô tả (`description`), danh mục (`category`) và đánh giá (`rating`).
- **Xử lý trạng thái UI (UI State Management)**: Tự động bật `ProgressBar` khi đang tải dữ liệu và hiển thị màn hình thông báo lỗi kết nối mạng kèm nút **Thử lại** (`btnRetry`) khi không có Internet.
- **Tải ảnh bất đồng bộ (Image Loading)**: Sử dụng thư viện Coil để tải và hiển thị ảnh sản phẩm mượt mà từ URL.

---

## 🛠 Công nghệ Sử dụng

- **Ngôn ngữ**: Kotlin
- **Thư viện Networking**: Retrofit 2.11.0 & OkHttp Logging Interceptor 4.12.0
- **Trình chuyển đổi JSON**: Gson Converter 2.11.0
- **Thư viện Tải ảnh**: Coil 2.7.0
- **Kiến trúc**: Clean MVVM (Model - View - ViewModel - Repository)
- **Xử lý bất đồng bộ**: Kotlin Coroutines & LiveData
- **Giao diện**: ViewBinding, RecyclerView + ListAdapter (DiffUtil), CardView, ConstraintLayout

---

## 📸 Minh chứng Kết quả Chạy Ứng dụng

### 1. Hiển thị danh sách sản phẩm thành công (MainActivity)
![6sanpham.png](6sanpham.png)

### 2. Màn hình chi tiết sản phẩm (DetailActivity - Bài tập mở rộng)
![6chitietsanpham.png](6chitietsanpham.png)

### 3. Giao diện thông báo lỗi kết nối mạng (Network Error)
![6loi'.png](6loi%27.png)