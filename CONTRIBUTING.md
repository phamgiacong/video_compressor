# 🤝 Quy định đóng góp & Git Workflow

Dự án này áp dụng quy tắc nghiêm ngặt về quản lý nhánh để đảm bảo mã nguồn trên môi trường Production luôn ổn định:

## 1. Nguyên tắc cốt lõi
- **Nhánh `main`:** Chỉ chứa mã nguồn chính thức đã được kiểm thử, ký số và sẵn sàng release lên Google Play.
- **TUYỆT ĐỐI KHÔNG:** Push code trực tiếp lên nhánh `main`.
- **TUYỆT ĐỐI KHÔNG:** Tự ý merge nhánh vào `main` khi chưa có sự cho phép.

## 2. Quy trình làm việc (Git Workflow)
1. Mọi tính năng mới hoặc bản vá lỗi (bugfix) đều phải xuất phát từ nhánh `develop` hoặc tạo nhánh riêng:
   ```bash
   git checkout develop
   git pull origin develop
   git checkout -b feature/ten-tinh-nang
   ```
2. Sau khi hoàn thành và test kỹ ở local, đẩy code lên nhánh của bạn:
   ```bash
   git push origin feature/ten-tinh-nang
   ```
3. Tạo **Pull Request (PR)** hướng về nhánh `develop` hoặc `main`.
4. Nhánh `main` **BẮT BUỘC** phải có ít nhất **1 lượt Approve (Phê duyệt)** từ chủ dự án (Maintainer / Tech Lead) thì nút Merge mới được mở. Khi merge vào `main`, hệ thống CD sẽ tự động đóng gói bản Release (AAB & APK).
