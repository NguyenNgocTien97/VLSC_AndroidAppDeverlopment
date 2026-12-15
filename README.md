# Lab 7: CameraX, Runtime Permissions & ImageCapture

## Thông tin sinh viên
- **Họ và tên:** Nguyễn Ngọc Tiến
- **MSSV:** 2500113793
- **Lớp / Môn học:** Phát triển Ứng dụng Di động Tích hợp AI (Buổi 09 - Lab 7)
- **Trường:** Cao đẳng Văn Lang Sài Gòn (VLSC)

---

## Giới thiệu ứng dụng
Ứng dụng **Lab7 CameraX** thực hiện các chức năng cốt lõi theo yêu cầu bài lab:
1. **Xin quyền Runtime Permission (Camera):** Kiểm tra và yêu cầu cấp quyền camera động (từ Android 6.0+) với `ActivityResultContracts.RequestPermission()`.
2. **CameraX Preview:** Hiển thị khung ngắm thời gian thực sử dụng `PreviewView` và `ProcessCameraProvider`, tích hợp vòng đời Activity (`LifecycleOwner`) giúp tự động quản lý phần cứng và tránh rò rỉ tài nguyên.
3. **Chụp ảnh (ImageCapture) & Chuyển đổi Bitmap:**
   - Chụp ảnh tĩnh chất lượng cao bằng `ImageCapture.takePicture`.
   - Chuyển đổi `ImageProxy` sang `Bitmap`, tối ưu bộ nhớ bằng `inSampleSize = 2` (tránh lỗi `OutOfMemoryError`).
   - Xoay ảnh đúng góc theo `rotationDegrees` của cảm biến camera.
   - Hiển thị ảnh vừa chụp lên `ImageView` (thumbnail) ở góc dưới bên trái và thông báo kích thước qua `Toast`.
   - Bắt buộc gọi `image.close()` trong khối `finally` để trả lại bộ đệm khung hình cho CameraX.
4. **Đổi Camera (Trước / Sau):** Cho phép chuyển đổi linh hoạt giữa camera trước (`CameraSelector.DEFAULT_FRONT_CAMERA`) và camera sau (`CameraSelector.DEFAULT_BACK_CAMERA`).

---

## Hướng dẫn chụp ảnh & sử dụng ứng dụng
1. **Khởi động ứng dụng:** Mở app lần đầu, hộp thoại xin quyền Camera xuất hiện -> Chọn **While using the app** (Cho phép khi dùng ứng dụng).
2. **Xem trước (Preview):** Màn hình hiển thị camera thời gian thực toàn màn hình.
3. **Chụp ảnh:** Hướng camera về phía vật thể/khung cảnh cần chụp, nhấn nút **"Chụp ảnh"** ở phía dưới màn hình.
4. **Xem kết quả:** Ảnh vừa chụp sẽ hiển thị thu nhỏ tại ô thumbnail góc dưới bên trái, đồng thời hiện Toast thông báo kích thước (ví dụ: `Đã chụp ảnh 1080 x 1920 px`).
5. **Chuyển đổi camera:** Nhấn nút **"Đổi Camera (Trước/Sau)"** ở góc trên bên phải để chuyển đổi góc quay camera.

---

## Ảnh chụp màn hình (Screenshots)
*Hướng dẫn: Lưu 4 ảnh chụp màn hình tương ứng với 4 bước vào thư mục `screenshots/` trong project:*

### 1. Chuẩn bị thiết bị / Máy ảo (AVD) & Cấu hình Camera
![anh2.jpg](anh2.jpg)

### 2. Cấp quyền Runtime Permissions
![anh1.jpg](anh1.jpg)

### 3. Thực hiện chụp ảnh (Hiển thị Thumbnail & Toast kích thước)
![anh3.jpg](anh3.jpg)

### 4. Thử nghiệm đổi Camera (Trước / Sau)
![anh4.jpg](anh4.jpg)

---

## Cấu trúc công nghệ
- **Language:** Kotlin
- **UI Layout:** ConstraintLayout, ViewBinding
- **Jetpack Libraries:** CameraX 1.4.1 (`camera-core`, `camera-camera2`, `camera-lifecycle`, `camera-view`)
- **Min SDK:** 24
