# PHÂN TÍCH NGHIỆP VỤ – QUẢN LÝ SINH VIÊN ĐẠI HỌC CHÍNH QUY (ĐH BÁCH KHOA – ĐH ĐÀ NẴNG)

> Bản v2, đã thu hẹp phạm vi. Tài liệu nháp để thảo luận trước khi chọn kiến trúc và viết SRS.
> Mục đích dự án: hiểu kiến trúc và áp dụng design pattern. Vì vậy chỉ giữ nghiệp vụ đủ phong phú để pattern có chỗ dùng, bỏ các phần thứ yếu.

## 0. Phạm vi đã chốt

| Mục | Quyết định |
|---|---|
| Đối tượng | Sinh viên **đại học chính quy** của Trường ĐH Bách khoa – ĐH Đà Nẵng (không có sau đại học, liên thông, từ xa) |
| Quy mô | Khoảng **3.000 sinh viên mới mỗi năm**, nên tổng khoảng 12.000–15.000 SV đang học (4–5 khóa) |
| Học phí | **Nằm trong hệ thống** |
| Tích hợp ngoài | **Không có** (không email, SMS, cổng thanh toán, báo cáo cấp trên) |
| Loại trừ | Ký túc xá, thư viện, xếp thời khóa biểu tự động, thi và coi thi, câu lạc bộ, văn bằng và in ấn chính thức |
| Trọng tâm | Sinh viên, hoạt động giảng dạy và học vụ liên quan |

### Thông tin về trường (từ tìm kiếm web)

- Quy định đào tạo hiện hành: **Quyết định 2244/QĐ-ĐHBK ngày 15/9/2021** (đào tạo đại học chính quy theo tín chỉ).
- SV được **rút học phần trong tuần thứ 2** của học kỳ chính, với điều kiện vẫn đủ số tín chỉ tối thiểu. Học phần hè và học phần mở theo nguyện vọng thì không được rút.
- Đăng ký học phần diễn ra **theo nhiều đợt, chia theo khóa** (thông báo học kỳ 2 năm 2025–2026 có 5 đợt). Điều này giúp tải đăng ký trải ra, không dồn vào một thời điểm.
- Trường có các chương trình hệ chất lượng cao Việt–Pháp (PFIEV) và khoa Khoa học công nghệ tiên tiến (FAST) học theo dự án.

**Chưa tìm được** nội dung chi tiết của Quyết định 2244: số tín chỉ tối thiểu và tối đa mỗi kỳ, tiêu chí cảnh báo học vụ, điều kiện buộc thôi học. Các giá trị ở dưới là giá trị tham khảo theo quy chế chung và được đánh dấu **[xác nhận]**. Nếu bạn có file quy định của trường, gửi tôi để chốt số liệu.

---

## 1. Các phân hệ (đã rút gọn từ 12 còn 8)

| # | Phân hệ | Nội dung chính | Ghi chú thu hẹp |
|---|---|---|---|
| A | Tổ chức đào tạo | Khoa, ngành, chương trình đào tạo, khóa, lớp sinh hoạt | Bỏ bộ môn, chuyên ngành chi tiết |
| B | Sinh viên | Hồ sơ, trạng thái, biến động học tập | Bỏ thông tin gia đình chi tiết, ngân hàng, tôn giáo |
| C | Học phần và CTĐT | Học phần, tiên quyết, khung chương trình | Giữ |
| D | Tổ chức giảng dạy | Học kỳ, lớp học phần, giảng viên, lịch học, phòng | Phòng và lịch chỉ để kiểm tra trùng |
| E | Đăng ký học phần | Đợt đăng ký, điều kiện, sĩ số, hủy và rút | Giữ, là phân hệ phức tạp nhất |
| F | Điểm và kết quả | Điểm thành phần, GPA, xếp loại, cảnh báo học vụ | Giữ |
| G | Học phí | Đơn giá tín chỉ, phải thu, thanh toán, miễn giảm, công nợ | Thanh toán ghi nhận thủ công |
| H | Rèn luyện, học bổng, kỷ luật | Điểm rèn luyện, học bổng khuyến khích học tập, kỷ luật | Bỏ khen thưởng chi tiết, CLB |
| I | Xét tốt nghiệp | Điều kiện, hồ sơ và trạng thái duyệt | Bỏ văn bằng |
| J | Tài khoản, phân quyền, nhật ký | Đăng nhập, vai trò, audit log | Giữ |

Thông báo chỉ còn **thông báo trong hệ thống** (không email, SMS). Báo cáo chỉ gồm vài thống kê cơ bản.

---

## 2. Thực thể, trường dữ liệu và giá trị

### 2.1. Tổ chức đào tạo (A)

| Thực thể | Trường |
|---|---|
| Khoa | mã, tên, trưởng khoa. Ví dụ Khoa CNTT, Cơ khí, Điện, Điện tử – Viễn thông, Hóa, Xây dựng, Môi trường, Quản lý dự án, FAST **[xác nhận danh sách]** |
| Ngành | mã, tên, khoa, tổng tín chỉ tối thiểu để tốt nghiệp, thời gian đào tạo chuẩn (thường 4,5–5 năm) |
| Chương trình đào tạo | mã, ngành, **hệ**: Đại trà, Chất lượng cao (PFIEV), Tiên tiến/FAST, Đặc thù **[xác nhận]**, năm áp dụng |
| Khóa tuyển sinh | mã (K21, K22…), năm nhập học |
| Lớp sinh hoạt | mã, chương trình, khóa, tên cố vấn học tập (chỉ lưu tên, không có vai trò riêng) |

### 2.2. Sinh viên (B)

| Nhóm | Trường |
|---|---|
| Định danh | mã SV, họ tên, ngày sinh, giới tính (Nam, Nữ, Khác), nơi sinh, dân tộc, quốc tịch, CCCD |
| Liên hệ | email, SĐT, địa chỉ thường trú, địa chỉ liên hệ |
| Phụ huynh | họ tên và SĐT người liên hệ (chỉ để lưu hồ sơ) |
| Tuyển sinh | phương thức xét tuyển (thi THPT, học bạ, đánh giá năng lực, tuyển thẳng), điểm đầu vào, khu vực ưu tiên (KV1, KV2-NT, KV2, KV3), đối tượng ưu tiên, ngày nhập học |
| Học vụ | ngành, chương trình, khóa, lớp sinh hoạt |
| Trạng thái | Đang học, Bảo lưu, Đình chỉ, Thôi học, Buộc thôi học, Đã tốt nghiệp |

**Biến động học tập:** loại (bảo lưu, quay lại, chuyển ngành, chuyển lớp, đình chỉ, thôi học), từ ngày, đến ngày, số quyết định, lý do.

### 2.3. Học phần và chương trình (C)

- **Học phần:** mã, tên, số tín chỉ, số tiết lý thuyết, số tiết thực hành, khoa phụ trách, loại (đại cương, cơ sở ngành, chuyên ngành, tự chọn, đồ án, thực tập).
- **Quan hệ học phần:** tiên quyết, học trước, song hành.
- **Khung chương trình:** (CTĐT, khóa) → học phần, kỳ dự kiến, bắt buộc hay tự chọn, nhóm tự chọn và số tín chỉ tối thiểu của nhóm.

### 2.4. Giảng dạy (D)

| Thực thể | Trường |
|---|---|
| Học kỳ | năm học, kỳ (1, 2, hè), ngày bắt đầu và kết thúc, hạn nhập điểm, hạn rút môn (hết tuần 2), trạng thái: Chuẩn bị, Đang đăng ký, Đang học, Chờ nhập điểm, Đã khóa điểm |
| Đợt đăng ký | học kỳ, nhóm khóa được đăng ký, thời gian mở và đóng (đăng ký chia đợt theo khóa) |
| Giảng viên | mã, họ tên, khoa, học vị, email |
| Lớp học phần | mã, học phần, học kỳ, sĩ số tối đa, sĩ số tối thiểu để mở lớp, giảng viên, trạng thái: Dự kiến, Mở đăng ký, Đóng, Đang học, Kết thúc, Hủy |
| Lịch học | thứ, tiết bắt đầu, số tiết, phòng |
| Phòng học | mã, sức chứa, loại (lý thuyết, thực hành) |

### 2.5. Đăng ký và điểm (E, F)

- **Đăng ký học phần:** SV, LHP, thời điểm, loại (học mới, học lại, học cải thiện), trạng thái (Thành công, Đã hủy, Đã rút, Bị từ chối), người thực hiện (SV hoặc phòng đào tạo).
- **Điểm:** thành phần (chuyên cần, giữa kỳ, thực hành, cuối kỳ), trọng số, điểm hệ 10, điểm chữ, điểm hệ 4, đạt hay không, trạng thái (Nháp, Đã nộp, Đã khóa), lịch sử sửa điểm (người sửa, lý do, giá trị cũ và mới).
- **Kết quả học kỳ:** GPA học kỳ, GPA tích lũy, tín chỉ đăng ký, đạt, tích lũy, xếp loại học lực, cảnh báo.

**Quy đổi điểm [xác nhận với trường]:**

| Hệ 10 | Chữ | Hệ 4 |
|---|---|---|
| 8.5–10 | A | 4.0 |
| 8.0–8.4 | B+ | 3.5 |
| 7.0–7.9 | B | 3.0 |
| 6.5–6.9 | C+ | 2.5 |
| 5.5–6.4 | C | 2.0 |
| 5.0–5.4 | D+ | 1.5 |
| 4.0–4.9 | D | 1.0 |
| dưới 4.0 | F | 0 |

**Xếp loại tốt nghiệp (hệ 4):** Xuất sắc 3.60–4.00, Giỏi 3.20–3.59, Khá 2.50–3.19, Trung bình 2.00–2.49.

### 2.6. Học phí (G)

| Thực thể | Trường |
|---|---|
| Đơn giá tín chỉ | theo ngành, hệ, khóa (đại trà, chất lượng cao, tiên tiến có đơn giá khác nhau) |
| Khoản phải thu | SV, học kỳ, số tiền (= tín chỉ đăng ký × đơn giá − miễn giảm), hạn nộp |
| Miễn giảm | loại, tỷ lệ, căn cứ |
| Thanh toán | số tiền, hình thức (tiền mặt, chuyển khoản), ngày, số chứng từ, người ghi nhận |
| Công nợ | tình trạng: Đã đủ, Còn nợ, Quá hạn |

Hệ thống ghi nhận thanh toán thủ công do cán bộ tài chính nhập, không kết nối cổng thanh toán.

### 2.7. Rèn luyện, học bổng, kỷ luật (H)

- **Điểm rèn luyện học kỳ (thang 100):** Xuất sắc 90–100, Tốt 80–89, Khá 65–79, Trung bình 50–64, Yếu 35–49, Kém dưới 35. Quy trình duyệt: SV tự đánh giá → lớp → khoa → phòng CTSV.
- **Học bổng khuyến khích học tập:** điều kiện (GPA học kỳ tối thiểu, rèn luyện tối thiểu, không kỷ luật), mức, danh sách xét theo học kỳ.
- **Kỷ luật:** hình thức (khiển trách, cảnh cáo, đình chỉ, buộc thôi học), lý do, thời hạn, số quyết định.
- **Cảnh báo học vụ:** theo GPA học kỳ, GPA tích lũy hoặc số tín chỉ nợ **[xác nhận ngưỡng]**. Cảnh báo nhiều lần liên tiếp thì buộc thôi học.

### 2.8. Xét tốt nghiệp (I)

- **Điều kiện:** đủ tín chỉ theo CTĐT, đủ nhóm tự chọn, GPA tích lũy tối thiểu 2.0, chuẩn đầu ra ngoại ngữ **[xác nhận]**, chứng chỉ GDQP và GDTC, không bị kỷ luật đình chỉ, không nợ học phí.
- **Hồ sơ xét tốt nghiệp:** Nháp → Hoàn thiện → Đã nộp → Đang xét duyệt → (Bị từ chối → quay lại Hoàn thiện) → Đã duyệt → Có quyết định.

### 2.9. Tài khoản và nhật ký (J)

- **Tài khoản:** username, mật khẩu băm, vai trò, đối tượng liên kết (SV hoặc GV), trạng thái (hoạt động, khóa), lần đăng nhập cuối, số lần sai.
- **Nhật ký thao tác:** ai, làm gì, trên đối tượng nào, lúc nào, giá trị trước và sau.
- **Thông báo trong hệ thống:** người nhận, sự kiện (có điểm mới, mở đợt đăng ký, nợ học phí, cảnh báo học vụ, kết quả xét duyệt), đã đọc hay chưa.

---

## 3. Vai trò và quyền (rút từ 8 còn 6)

| Vai trò | Quyền chính |
|---|---|
| Sinh viên | Xem hồ sơ, điểm, học phí, lịch của mình. Đăng ký, hủy, rút môn. Tự đánh giá rèn luyện. Nộp hồ sơ tốt nghiệp. |
| Giảng viên | Xem danh sách lớp mình dạy. Nhập và sửa điểm môn mình phụ trách trong hạn. |
| Cán bộ Khoa | Quản lý CTĐT, mở lớp học phần, phân công giảng viên, duyệt rèn luyện cấp khoa, xem SV của khoa. |
| Phòng Đào tạo | Quản lý học kỳ, đợt đăng ký, lịch, khóa điểm, xét cảnh báo học vụ và tốt nghiệp. |
| Phòng CTSV và Tài chính | CTSV: trạng thái SV, rèn luyện, học bổng, kỷ luật. Tài chính: đơn giá, phải thu, ghi nhận thanh toán, miễn giảm. |
| Quản trị hệ thống | Tài khoản, phân quyền, cấu hình tham số, xem nhật ký. |

---

## 4. Quy tắc nghiệp vụ trọng yếu

1. **Đăng ký học phần** chỉ thành công khi đủ điều kiện:
   - đang trong đợt đăng ký của khóa mình;
   - SV ở trạng thái Đang học;
   - đã đạt môn tiên quyết;
   - LHP còn chỗ;
   - không trùng lịch với LHP đã đăng ký;
   - tổng tín chỉ nằm trong khoảng cho phép **[xác nhận, tham khảo 14–25; thấp hơn nếu đang bị cảnh báo]**;
   - không nợ học phí kỳ trước (nếu trường quy định).
2. **Rút học phần** chỉ trong tuần 2, và tổng tín chỉ còn lại không dưới mức tối thiểu.
3. **Điểm** chỉ sửa được khi chưa khóa. Sau khi khóa phải có quyết định và ghi vết.
4. **Học lại và cải thiện:** dùng điểm cao nhất hoặc điểm mới nhất để tính GPA (tham số cấu hình).
5. **Mã SV** duy nhất và không đổi. Không xóa cứng SV, chỉ chuyển trạng thái.
6. **Chuyển trạng thái SV** theo máy trạng thái. Ví dụ từ Đã tốt nghiệp không thể quay về Đang học.
7. **Học phí** của kỳ được tính từ các học phần đăng ký thành công. Khi SV hủy hoặc rút môn thì phải thu được tính lại.
8. Mọi thay đổi dữ liệu nhạy cảm (điểm, trạng thái, học phí) phải có nhật ký.
9. **Phân quyền theo dữ liệu**, không chỉ theo chức năng. Ví dụ GV chỉ nhập điểm lớp mình dạy, SV chỉ xem dữ liệu của mình.

---

## 5. Hiện trạng code SV-MVC (đối chiếu)

**Đã có:** đăng nhập (ADMIN, STUDENT), SV (xem, thêm, xóa), học phần (xem, thêm), lớp học phần (xem, tạo, đăng ký SV, xem DS SV), tài khoản (xem, cấp, reset mật khẩu).

**Lỗi hoặc thiếu:**
- `schema.sql` trống.
- `sua_sinh_vien` gọi `dao.update` nhưng DAO không có hàm này.
- Đăng ký LHP không kiểm tra trùng, sĩ số, tín chỉ.
- SV đăng nhập vẫn tự nhập mã SV khi đăng ký, nên có thể đăng ký hộ người khác.
- Ngày sinh nhập `DD/MM/YYYY` nhưng cột là kiểu date.
- Chưa có điểm, giảng viên, học kỳ, học phí.
- Xóa SV là xóa cứng, trái quy tắc 5.

---

## 6. Gợi ý ban đầu: nghiệp vụ nào hợp với pattern nào (để thảo luận, chưa phải thiết kế)

| Nghiệp vụ | Pattern có thể dùng | Lý do |
|---|---|---|
| Kiểm tra đủ điều kiện đăng ký (nhiều luật nối tiếp) | Chain of Responsibility | Mỗi luật là một bộ xử lý, thêm luật không sửa code cũ |
| Quy tắc quy đổi điểm, tính GPA (học lại lấy cao nhất hay mới nhất) | Strategy | Thay thuật toán theo cấu hình |
| Trạng thái SV, LHP, học kỳ, hồ sơ tốt nghiệp | State | Mỗi trạng thái cho phép hành động khác nhau |
| Nhập điểm xong thì tạo thông báo, ghi log, tính lại GPA và học phí | Observer | Một sự kiện, nhiều bên phản ứng |
| Xét tốt nghiệp đại trà, chất lượng cao, tiên tiến có cùng khung nhưng khác bước | Template Method | Khung chung, bước riêng theo hệ |
| Tạo SV, CTĐT theo hệ đào tạo | Factory / Abstract Factory | Tạo đối tượng theo hệ |
| Cây Khoa → Ngành → CTĐT → Khóa → Lớp → SV | Composite | Thống kê, duyệt theo cây |
| Duyệt danh sách SV theo nhiều cách (theo lớp, khóa, trạng thái) | Iterator | |
| Phân quyền theo dữ liệu (GV chỉ lớp mình, SV chỉ của mình) | Proxy | Kiểm tra quyền trước khi vào dịch vụ thật |
| Một điểm vào đơn giản cho quy trình nhiều bước (đăng ký + tính học phí + thông báo) | Facade | |
| Hủy đăng ký, sửa điểm có hoàn tác | Command (Memento) | Lưu lịch sử, undo |
| Dùng chung dữ liệu lặp (thông tin lớp, CTĐT cho hàng nghìn SV) | Flyweight | Tiết kiệm bộ nhớ |
| Cấu hình toàn hệ thống (bảng quy đổi điểm, hạn mức tín chỉ) | Singleton | |
| Học phí cộng dồn các khoản (miễn giảm, học bổng) | Decorator | Gắn thêm khoản điều chỉnh lên mức gốc |

---

## 7. Điểm cần chốt tiếp

| # | Câu hỏi | Gợi ý của tôi |
|---|---|---|
| 1 | Bạn có file Quyết định 2244 (hoặc quy chế của trường) không? Cần để chốt tín chỉ tối thiểu/tối đa, cảnh báo học vụ, buộc thôi học. | Nếu không có, dùng giá trị tham khảo ở trên làm cấu hình |
| 2 | Danh sách khoa, hệ đào tạo (đại trà, chất lượng cao PFIEV, tiên tiến FAST, đặc thù): đúng chưa, có thiếu không? | Tôi dùng danh sách ở mục 2.1 |
| 3 | Giảng viên có tài khoản và tự nhập điểm không, hay phòng đào tạo nhập hộ? | Giảng viên tự nhập |
| 4 | Quy mô 3.000 SV mới/năm, đăng ký chia đợt theo khóa: có cần xử lý nhiều người đăng ký cùng lúc cho một lớp sắp đầy không? | Có, vì đây là điểm đáng bàn nhất khi chọn kiến trúc |
| 5 | Ứng dụng chạy dạng nào: console, web, hay chưa quan trọng? | Bàn ở bước kiến trúc |

## 8. Bước tiếp theo

1. Bạn xác nhận mục 7 (câu nào chưa rõ cứ ghi "chưa rõ").
2. Thảo luận kiến trúc. Với quy mô 12–15 nghìn SV và đăng ký chia đợt, hướng **một khối chia module** (modular monolith) có vẻ phù hợp hơn microservice. Tôi sẽ phân tích ưu nhược điểm và so sánh với DDD, MVC phân tầng.
3. Viết SRS chi tiết.

Nguồn tham khảo: [Thông tin tư vấn học tập tân sinh viên khóa 2022 (DUT)](https://cauduongbkdn.dut.udn.vn/wp-content/uploads/2022/12/thong-tin-buoi-tu-van-hoc-tap-cho-tan-sinh-vien-khoa-2022.pdf), [Thông báo đăng ký học kỳ 2 năm 2025–2026 (DUT)](https://sv.dut.udn.vn/download/2025-11-20_TB_dangkyhoc_ky2-25-26_Final.pdf), [Lịch đăng ký học kỳ 1 năm 2026–2027 (DUT)](https://sv.dut.udn.vn/download/2610_Lichdangkyhocky1-26-27.pdf).
