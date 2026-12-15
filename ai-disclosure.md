# AI Disclosure (Nhật ký minh bạch sử dụng AI)

- **Công cụ AI sử dụng:** AI Assistant trong Android Studio / IDE.
- **Yêu cầu (Prompt) chính:** Hỗ trợ cấu hình `build.gradle.kts`, `libs.versions.toml`, thiết kế giao diện `activity_main.xml` và viết logic CameraX `MainActivity.kt` (Runtime Permissions, Preview, ImageCapture, chuyển đổi ImageProxy sang Bitmap xoay đúng chiều, quản lý vòng đời LifecycleOwner).
- **Phần do AI hỗ trợ:** 
  - Cấu hình các dependency phiên bản CameraX (`1.4.1`) và ViewBinding.
  - Viết hàm `imageProxyToBitmap` xử lý byte buffer, giảm mẫu (`inSampleSize`) và xoay ma trận (`Matrix`) theo `rotationDegrees`.
  - Cấu hình `ProcessCameraProvider` gắn kết vòng đời với `LifecycleOwner`.
- **Mức độ hiểu và kiểm soát của sinh viên:**
  - Đã đọc hiểu cơ chế hoạt động của Use Case trong CameraX, quy tắc bắt buộc `image.close()` trong khối `finally` để tránh đứng máy khi chụp liên tiếp.
  - Nắm vững quy trình xin quyền `ActivityResultContracts.RequestPermission()` đặt ở cấp độ thuộc tính của Activity.
