# QUYẾT ĐỊNH KIẾN TRÚC – HỆ THỐNG QUẢN LÝ SINH VIÊN ĐH BÁCH KHOA ĐÀ NẴNG

> Bản đề xuất, có thể điều chỉnh. Mỗi quyết định ghi kèm lý do để bạn phản biện.

## 1. Dữ kiện đầu vào

| Yếu tố | Giá trị | Hệ quả kiến trúc |
|---|---|---|
| Quy mô | 12–15 nghìn SV đang học, 3.000 SV mới/năm | Dữ liệu nhỏ (khoảng 80 nghìn dòng đăng ký/học kỳ), một CSDL quan hệ dư sức |
| Tải đỉnh | Mở đợt đăng ký, chia đợt theo khóa, mỗi đợt khoảng 3–4 nghìn SV | Cần xử lý tranh chấp chỗ ngồi chính xác, không cần scale ngang |
| Nghiệp vụ | Nhiều quy tắc, nhiều trạng thái, nhiều bên liên quan | Cần mô hình miền rõ ràng |
| Mục đích dự án | Học kiến trúc và design pattern | Cần ranh giới module rõ để pattern có chỗ dùng tự nhiên |
| Nhóm thực hiện | Nhỏ (sinh viên) | Chi phí vận hành phải thấp |
| Nền tảng | Web, đã có PostgreSQL, chủ dự án chọn Java và Spring Boot | Java 21, Spring Boot 3, PostgreSQL |

## 2. So sánh các hướng

| Hướng | Ưu | Nhược | Kết luận |
|---|---|---|---|
| MVC phân tầng một khối (như SV-MVC hiện tại) | Đơn giản | Nghiệp vụ dồn vào tầng BO, các module dính vào nhau, khó thấy ranh giới | Không đủ cho 10 phân hệ |
| Microservice | Scale và deploy độc lập | Giao dịch phân tán (đăng ký + chỗ ngồi + học phí phải nhất quán), vận hành phức tạp, quá mức so với quy mô | **Loại** |
| DDD | Bám nghiệp vụ, có Bounded Context, Aggregate | Là phương pháp mô hình hóa, không tự quy định cách triển khai | **Dùng làm cách mô hình hóa** |
| **Modular Monolith** | Một khối triển khai, giao dịch ACID, ranh giới module rõ, sau này tách service được | Cần kỷ luật giữ ranh giới | **Chọn** |

## 3. Quyết định

**Modular Monolith kết hợp DDD, mỗi module theo kiến trúc phân tầng kiểu Hexagonal (Ports and Adapters).**

1. **Một ứng dụng web, một CSDL PostgreSQL**, mỗi module sở hữu các bảng của mình (tiền tố schema riêng).
2. **Mỗi phân hệ A–J là một Bounded Context / module.** Module chỉ gọi nhau qua giao diện công khai (application service) hoặc qua sự kiện miền, không truy cập bảng của nhau.
3. **Trong mỗi module có 4 tầng:**
   - `domain`: entity, value object, aggregate, domain service, domain event. Không phụ thuộc framework.
   - `application`: use case, facade, command handler. Điều phối giao dịch.
   - `infrastructure`: repository (PostgreSQL), adapter file, sinh báo cáo.
   - `interface`: API REST và giao diện web.
4. **Sự kiện miền chạy trong tiến trình (in-process event bus)**, cùng giao dịch hoặc ngay sau commit. Không dùng message broker.
5. **Tranh chấp chỗ ngồi** xử lý bằng giao dịch và khóa dòng (`UPDATE ... WHERE da_dang_ky < si_so_toi_da` trả về số dòng ảnh hưởng, hoặc `SELECT ... FOR UPDATE`). Ràng buộc duy nhất `(sinh_vien, lop_hoc_phan)` chặn đăng ký trùng. Đảm bảo không vượt sĩ số.
6. **Nhật ký thao tác** ghi cùng giao dịch với thay đổi dữ liệu.

## 4. Các module và phụ thuộc

```mermaid
flowchart LR
    IAM[identity<br/>tài khoản, phân quyền, audit]
    ORG[organization<br/>khoa, ngành, CTĐT, khóa, lớp]
    STU[student<br/>hồ sơ, trạng thái]
    CUR[curriculum<br/>học phần, khung CTĐT]
    OFF[offering<br/>học kỳ, LHP, lịch]
    REG[registration<br/>đăng ký, rút, hủy]
    GRD[grading<br/>điểm, GPA, cảnh báo]
    FIN[tuition<br/>học phí, thanh toán]
    SAF[student_affairs<br/>rèn luyện, học bổng, kỷ luật]
    GRA[graduation<br/>xét tốt nghiệp]
    NTF[notification]
    RPT[reporting]
    STU --> ORG
    CUR --> ORG
    OFF --> CUR
    REG --> STU
    REG --> OFF
    REG --> CUR
    REG --> GRD
    REG --> FIN
    GRD --> OFF
    FIN --> REG
    SAF --> GRD
    GRA --> GRD
    GRA --> FIN
    GRA --> SAF
    GRA --> CUR
    NTF -.sự kiện.-> REG
    NTF -.sự kiện.-> GRD
    NTF -.sự kiện.-> GRA
    RPT --> STU
    RPT --> GRD
```

Quy tắc phụ thuộc: mũi tên liền là gọi trực tiếp qua giao diện công khai, mũi tên đứt là lắng nghe sự kiện. Không có vòng phụ thuộc. `FIN` lắng nghe sự kiện từ `REG` để tính lại học phí.

## 5. Công nghệ đề xuất

| Lớp | Lựa chọn | Lý do |
|---|---|---|
| Ngôn ngữ | Java 21 (LTS) | Chủ dự án chọn; có record, sealed interface, pattern matching phù hợp mô hình miền |
| Web backend | Spring Boot 3 (Spring Web MVC) | Hệ sinh thái đầy đủ, DI sẵn có, tách tầng rõ |
| CSDL | PostgreSQL | Đã dùng, hỗ trợ khóa dòng và ràng buộc tốt |
| Truy cập dữ liệu | Spring Data JPA (Hibernate) + Flyway | Repository và migration có phiên bản |
| Giao diện | Thymeleaf (máy chủ sinh trang) hoặc SPA gọi REST API. Chọn sau, không ảnh hưởng SRS | |
| Mật khẩu | Spring Security + Argon2 hoặc bcrypt | Thay SHA-256 không muối trong code hiện tại |
| Kiểm thử | JUnit 5, Testcontainers (PostgreSQL), ArchUnit, Spring Modulith | Kiểm thử miền không cần CSDL; kiểm tra ranh giới module |

## 6. Bản đồ design pattern

Mỗi pattern có một vị trí cụ thể, chọn vì nghiệp vụ cần chứ không gắn cho đủ.

| Pattern | Vị trí áp dụng | Module | Mức |
|---|---|---|---|
| Chain of Responsibility | Chuỗi kiểm tra điều kiện đăng ký học phần | registration | Bắt buộc |
| Strategy | Quy đổi điểm, tính GPA khi học lại (cao nhất hay mới nhất), xếp loại | grading | Bắt buộc |
| State | Trạng thái SV, LHP, học kỳ, hồ sơ tốt nghiệp | student, offering, graduation | Bắt buộc |
| Observer | Sự kiện miền: điểm mới, đăng ký, rút môn, đổi trạng thái → thông báo, tính lại học phí, ghi log | toàn hệ thống | Bắt buộc |
| Command | Thao tác ngoại lệ của Phòng Đào tạo (đăng ký hộ, hủy hộ) có lịch sử và hoàn tác | registration | Bắt buộc |
| Memento | Chụp lại điểm trước khi sửa để khôi phục | grading | Nên có |
| Template Method | Khung xét tốt nghiệp chung, bước riêng theo hệ | graduation | Bắt buộc |
| Abstract Factory | Bộ chính sách theo hệ đào tạo (hạn mức tín chỉ, đơn giá, điều kiện tốt nghiệp) | organization | Bắt buộc |
| Factory Method | Tạo hồ sơ SV nhập học theo hệ, kiểm tra điều kiện đầu vào | student | Nên có |
| Builder | Dựng hồ sơ SV nhiều nhóm trường từ file nhập học | student | Nên có |
| Prototype | Sao chép khung CTĐT từ khóa trước; sao chép LHP từ học kỳ trước | curriculum, offering | Nên có |
| Adapter | Đọc file nhập học (CSV, Excel) về chung một giao diện | student | Nên có |
| Bridge | Loại báo cáo × định dạng xuất (CSV, PDF, Excel) | reporting | Nên có |
| Composite | Cây Khoa → Ngành → CTĐT → Khóa → Lớp → SV để thống kê | organization | Nên có |
| Decorator | Học phí gốc + miễn giảm + học bổng + phụ phí học lại | tuition | Bắt buộc |
| Facade | Cổng đăng ký học phần, cổng xét tốt nghiệp (một điểm vào cho quy trình nhiều bước) | application layer | Bắt buộc |
| Proxy | Kiểm tra quyền theo dữ liệu trước khi vào dịch vụ thật (GV chỉ lớp mình, SV chỉ của mình) | identity | Bắt buộc |
| Mediator | Duyệt hồ sơ tốt nghiệp liên phòng ban (Đào tạo, Tài chính, CTSV, Khoa) | graduation | Nên có |
| Singleton | Bộ đọc tham số cấu hình (bảng quy đổi điểm, hạn mức) | config | Nên có |
| Iterator | Duyệt phân trang danh sách SV, duyệt cây tổ chức | student, organization | Có thể |
| Flyweight | Dùng chung thông tin lớp, CTĐT khi nạp hàng nghìn SV để xuất báo cáo | reporting | Có thể |

## 7. Rủi ro và cách giảm

| Rủi ro | Cách giảm |
|---|---|
| Lạm dụng pattern, code rối | Mỗi pattern gắn một nghiệp vụ trong SRS (mục 7 của SRS). Mức "Có thể" được cắt đầu tiên nếu thiếu thời gian |
| Module dính nhau | Kiểm tra ranh giới module bằng Spring Modulith (`ApplicationModules.verify()`) và ArchUnit trong test, chạy ở CI |
| Tranh chấp đăng ký | Kiểm thử đồng thời với nhiều luồng, chạy trước khi nộp |
| Sai ngưỡng quy chế | Mọi ngưỡng là tham số cấu hình, đổi không cần sửa code |
| Khối lượng lớn so với nhóm nhỏ | Phân mức ưu tiên Must/Should/Could trong SRS, làm theo mức |
