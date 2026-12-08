# AI Disclosure / Khai báo sử dụng AI

- **Môn học**: Phát triển Ứng dụng Di động Tích hợp AI
- **Bài lab**: Lab 6 - RESTful API & Retrofit (kèm Bài tập mở rộng)
- **Mã số sinh viên**: 2500113793

## Công cụ AI sử dụng
- **AI Assistant**: Android Studio AI Agent

## Nội dung hỗ trợ từ AI
1. Đọc và phân tích tài liệu bài giảng `Session 08 Lab 06_Retrofit_VLSC.pdf` và yêu cầu Bài tập mở rộng.
2. Tạo cấu trúc package theo mô hình MVVM (`model`, `api`, `repository`, `viewmodel`, `adapter`, `ui`).
3. Khai báo dependencies trong `libs.versions.toml` và `build.gradle.kts`.
4. Định nghĩa Data Model `Product` và `Rating`, thêm endpoint `@GET("products/{id}")` với `@Path("id")` trong `ApiService.kt`.
5. Tạo `DetailViewModel.kt`, `activity_detail.xml` và `DetailActivity.kt` để hiển thị mô tả chi tiết (`description`) và đánh giá (`rating`).
6. Xử lý chuyển màn hình và truyền `product.id` qua Intent khi click item trong `MainActivity`.
