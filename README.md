# QLSV_KTPM

Hệ thống quản lý sinh viên đại học chính quy – Đại học Bách khoa, Đại học Đà Nẵng.
Dự án học tập về kiến trúc phần mềm và design pattern.

**Công nghệ:** Java 21, Spring Boot 3, Spring Modulith, Spring Data JPA, Flyway, PostgreSQL.
**Kiến trúc:** Modular Monolith + DDD, mỗi module theo Hexagonal (xem `docs/KIEN_TRUC.md`).

## Tài liệu
- `docs/PHAN_TICH_NGHIEP_VU.md` – phân tích nghiệp vụ
- `docs/KIEN_TRUC.md` – quyết định kiến trúc, bản đồ design pattern
- `docs/SRS.md` – đặc tả yêu cầu (106 FR)

## Cấu trúc
```
src/main/java/vn/edu/dut/qlsv/
  identity/  organization/  student/  curriculum/  offering/  registration/
  grading/  tuition/  studentaffairs/  graduation/  notification/  reporting/  config/
```
Mỗi package là một module. Mã nội bộ đặt trong package con (`domain`, `application`, `infrastructure`, `web`);
module khác chỉ dùng API ở package gốc. `ModularityTests` kiểm tra ranh giới này.

## Chạy
```
docker compose up -d        # PostgreSQL
./mvnw spring-boot:run
./mvnw test
```
