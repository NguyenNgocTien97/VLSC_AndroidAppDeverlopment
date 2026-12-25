# VLSC Smart OCR Scanner — Lab 9: On-device AI (Google ML Kit OCR với CameraX)

- Tên: Nguyễn Ngọc Tiến 
- MSSV: 2500113793 

Ứng dụng Android thực hành quét chữ thời gian thực từ camera sử dụng **Google ML Kit Text Recognition v2 (bundled)** và **CameraX**.

---

## 1. Mục đích và Tính năng chính

### Mục đích
- Xây dựng ứng dụng quét văn bản trực tiếp từ luồng khung hình camera (Real-time OCR) chạy hoàn toàn trên thiết bị (On-device AI).
- Áp dụng kiến trúc **MVVM** (ViewModel + StateFlow), **ViewBinding**, và quản lý vòng đời bộ nhớ chặt chẽ.

### Tính năng chính
- **Quét chữ thời gian thực (Real-time Scanning):** Phân tích luồng camera liên tục qua `ImageAnalysis` với chiến lược backpressure `STRATEGY_KEEP_ONLY_LATEST`.
- **Tối ưu chống nhấp nháy UI (Stable Candidate Text):** Phản hồi tức thì và giữ văn bản hiển thị ổn định qua các khung hình liên tiếp.
- **Tạm dừng / Tiếp tục (Pause / Resume):** Nút tạm dừng cho phép dừng nhận diện ngay lập tức để giữ nguyên văn bản cần xem và sao chép.
- **Sao chép văn bản (Copy to Clipboard):** Sao chép nhanh chuỗi văn bản đã trích xuất vào bộ nhớ tạm hệ thống.
- **Tối ưu độ phân giải phân tích:** Đặt độ phân giải `1920x1080` (1080p) bằng `ResolutionSelector` giúp nét chữ rõ ràng hơn.

---

## 2. Cấu trúc mã nguồn

```text
app/src/main/
├── AndroidManifest.xml
├── java/vn/edu/vlsc/lab9/
│   ├── MainActivity.kt        # View: Quản lý CameraX lifecycle, permission và UI events
│   ├── OcrViewModel.kt        # ViewModel: Xử lý StateFlow, khử rung UI và chống nhấp nháy
│   ├── OcrAnalyzer.kt         # Analyzer: Nhận ImageProxy, chuyển InputImage và gọi ML Kit
│   └── OcrRepository.kt       # Repository: Bọc TextRecognizer (ML Kit bundled)
└── res/
    ├── layout/
    │   └── activity_main.xml  # Layout chính (PreviewView, MaterialCardView, Buttons)
    └── values/
        ├── strings.xml        # Khai báo chuỗi ứng dụng
        └── themes.xml         # Theme Material 3 (NoActionBar)
```

---

## 3. Yêu cầu môi trường & Thư viện

- **Android Studio:** 2024.1 / 2026.1+
- **Compile SDK:** 35 / 37
- **Min SDK:** 24 (Android 7.0)
- **Kotlin:** 2.0.21+
- **Thư viện chính:**
  - `com.google.mlkit:text-recognition:16.0.1` (Bundled - Offline execution)
  - `androidx.camera:camera-core:1.4.1`
  - `androidx.camera:camera-camera2:1.4.1`
  - `androidx.camera:camera-lifecycle:1.4.1`
  - `androidx.camera:camera-view:1.4.1`
  - `androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7`

---

## 4. Các bước chạy thử

1. Mở dự án trong Android Studio.
2. Thực hiện **Sync Project with Gradle Files**.
3. Kết nối thiết bị Android thật (khuyến nghị) hoặc Emulator hỗ trợ camera.
4. Nhấn **Run (Shift + F10)**.
5. Cấp quyền truy cập Camera khi được hỏi.
6. Đưa văn bản hoặc thẻ sinh viên/hóa đơn vào khung camera để xem kết quả trích xuất.

---

## 5. Hình ảnh kết quả thực tế (Screenshots)

> [!NOTE]
> Lưu 2 file ảnh màn hình vào thư mục `screenshots/` nằm ở gốc dự án với tên file chính xác như bên dưới để hiển thị trên GitHub:

### 📸 1. Quét trực tiếp (Live Scan)
*Lưu ảnh chụp màn hình ứng dụng đang quét trực tiếp vào: `screenshots/scan_live.png`*

![anh1.jpg](anh1.jpg)

---

### 📸 2. Quét 1 lần / Tạm dừng (One Shot / Paused Scan)
*Lưu ảnh chụp màn hình ứng dụng ở trạng thái tạm dừng vào: `screenshots/scan_one_shot.png`*

![anh2.jpg](anh2.jpg)

---

## 6. Giới hạn đã biết (Known Limitations)

- Mô hình ML Kit Text Recognition Latin bundled (v16.0.1) được tối ưu cho ký tự Latin tiêu chuẩn. Khi đọc tiếng Việt có dấu chồng (như `ệ`, `ữ`, `ổ`, `đ`), ký tự có thể bị nhận nhầm hoặc bỏ qua dấu.
- Trong môi trường thiếu sáng hoặc camera rung mạnh, kết quả OCR có thể chưa đạt độ chính xác tối đa.
