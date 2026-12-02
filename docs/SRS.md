# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SRS)

## HỆ THỐNG QUẢN LÝ SINH VIÊN ĐẠI HỌC CHÍNH QUY – ĐẠI HỌC BÁCH KHOA, ĐẠI HỌC ĐÀ NẴNG

| Mục | Nội dung |
|---|---|
| Phiên bản | 1.0 (bản nháp để duyệt) |
| Ngày | 01/12/2026 |
| Chuẩn tham chiếu | Cấu trúc theo ISO/IEC/IEEE 29148 |
| Tài liệu liên quan | `PHAN_TICH_NGHIEP_VU.md`, `KIEN_TRUC.md` |
| Ký hiệu | Giá trị đánh dấu **[xác nhận]** là giá trị tham khảo theo quy chế chung, chưa đối chiếu với Quyết định 2244/QĐ-ĐHBK của trường. Tất cả đều là tham số cấu hình (mục 9). |

---

## 1. GIỚI THIỆU

### 1.1. Mục đích
Tài liệu mô tả đầy đủ yêu cầu của hệ thống web quản lý sinh viên đại học chính quy của Trường ĐH Bách khoa – ĐH Đà Nẵng, làm cơ sở cho thiết kế, cài đặt và kiểm thử. Đây đồng thời là dự án học tập về kiến trúc phần mềm và design pattern, nên SRS có mục truy vết yêu cầu tới pattern (mục 7).

### 1.2. Phạm vi
**Trong phạm vi:** quản lý tổ chức đào tạo, hồ sơ sinh viên, học phần và chương trình đào tạo, tổ chức lớp học phần, đăng ký học phần, điểm và kết quả học tập, học phí, rèn luyện – học bổng – kỷ luật, xét tốt nghiệp, tài khoản và nhật ký, thông báo trong hệ thống, thống kê cơ bản.

**Ngoài phạm vi:** đào tạo sau đại học, liên thông, từ xa; ký túc xá; thư viện; xếp thời khóa biểu tự động; tổ chức thi và coi thi; câu lạc bộ; cấp và in văn bằng; tích hợp hệ thống ngoài (email, SMS, cổng thanh toán, báo cáo cấp trên).

### 1.3. Định nghĩa và viết tắt

| Thuật ngữ | Giải thích |
|---|---|
| SV, GV | Sinh viên, Giảng viên |
| CTĐT | Chương trình đào tạo |
| HP | Học phần (môn học) |
| LHP | Lớp học phần: một lần mở học phần trong một học kỳ |
| Hệ | Loại chương trình: Đại trà, Chất lượng cao, Tiên tiến, Đặc thù **[xác nhận]** |
| GPA | Điểm trung bình tích lũy hệ 4 |
| Tín chỉ tích lũy | Tổng tín chỉ các học phần đã đạt |
| Cảnh báo học vụ | Cảnh báo do kết quả học tập thấp |
| Aggregate | Cụm đối tượng miền được thay đổi trong một giao dịch |
| RBAC | Phân quyền theo vai trò |

### 1.4. Tổng quan tài liệu
Mục 2 mô tả tổng quan, mục 3 là yêu cầu chức năng, mục 4 là dữ liệu, mục 5 là yêu cầu phi chức năng, mục 6 là giao diện, mục 7 là ràng buộc kiến trúc và truy vết pattern, mục 8 là ma trận phân quyền, mục 9 là tham số cấu hình, mục 10 là các điểm còn mở.

---

## 2. MÔ TẢ TỔNG QUAN

### 2.1. Bối cảnh sản phẩm
Ứng dụng web độc lập, một khối triển khai (modular monolith), một CSDL PostgreSQL, không tích hợp hệ thống ngoài. Thay thế mô hình thử nghiệm SV-MVC (console) hiện có.

### 2.2. Quy mô
- Khoảng 3.000 SV mới mỗi năm, tổng 12.000–15.000 SV đang học.
- Đăng ký học phần chia đợt theo khóa, mỗi đợt khoảng 3.000–4.000 SV.
- Mỗi học kỳ khoảng 80.000 bản ghi đăng ký, 300.000 bản ghi điểm thành phần.

### 2.3. Người dùng

| Vai trò | Mô tả | Số lượng ước tính |
|---|---|---|
| Sinh viên | Người học | 12.000–15.000 |
| Giảng viên | Giảng dạy và nhập điểm | Vài trăm |
| Cán bộ Khoa | Quản lý CTĐT, mở lớp, duyệt rèn luyện cấp khoa | Mỗi khoa vài người |
| Phòng Đào tạo | Quản lý học kỳ, đăng ký, khóa điểm, xét cảnh báo và tốt nghiệp | Vài người |
| Phòng CTSV và Tài chính | CTSV: trạng thái SV, rèn luyện, học bổng, kỷ luật. Tài chính: học phí | Vài người |
| Quản trị hệ thống | Tài khoản, cấu hình, nhật ký | 1–2 người |

### 2.4. Môi trường vận hành và ràng buộc
- RC-1. Ứng dụng web, truy cập qua trình duyệt hiện đại (Chrome, Edge, Firefox, Safari bản mới trong 2 năm).
- RC-2. Java 21, Spring Boot 3, PostgreSQL, triển khai một máy chủ.
- RC-3. Giao diện tiếng Việt, mã hóa UTF-8, múi giờ Asia/Ho_Chi_Minh.
- RC-4. Kiến trúc modular monolith kết hợp DDD (xem `KIEN_TRUC.md`).
- RC-5. Mọi ngưỡng quy chế là tham số cấu hình, không viết cứng trong code.

### 2.5. Giả định và phụ thuộc
- GĐ-1. Dữ liệu SV nhập học được cung cấp dưới dạng file CSV hoặc Excel mỗi năm.
- GĐ-2. Việc nộp học phí diễn ra ngoài hệ thống, cán bộ tài chính ghi nhận thủ công.
- GĐ-3. Thời khóa biểu (lịch học, phòng) do Khoa nhập, hệ thống chỉ kiểm tra xung đột.
- GĐ-4. Giảng viên tự nhập điểm môn mình phụ trách.
- GĐ-5. Mỗi SV thuộc đúng một ngành, một CTĐT, một lớp sinh hoạt tại một thời điểm.

---

## 3. YÊU CẦU CHỨC NĂNG

**Quy ước:** mức ưu tiên **M** (Must, bắt buộc), **S** (Should, nên có), **C** (Could, có thể). Mã yêu cầu dạng `FR-<Module>-<số>`.

### 3.1. Tài khoản, phân quyền, nhật ký (module IAM)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-IAM-01 | Đăng nhập bằng tên đăng nhập và mật khẩu. Thông báo lỗi chung chung ("Sai thông tin đăng nhập"), không tiết lộ tên đăng nhập có tồn tại hay không. | Mọi người dùng | M |
| FR-IAM-02 | Khóa tài khoản tạm thời sau N lần nhập sai liên tiếp (N=5, **cấu hình**), mở khóa tự động sau 15 phút hoặc do Quản trị mở. | Hệ thống | M |
| FR-IAM-03 | Đăng xuất. Phiên hết hạn sau 30 phút không hoạt động. | Mọi người dùng | M |
| FR-IAM-04 | Đổi mật khẩu của chính mình (yêu cầu mật khẩu cũ). Mật khẩu tối thiểu 8 ký tự gồm chữ và số. | Mọi người dùng | M |
| FR-IAM-05 | Quản trị đặt lại mật khẩu cho người dùng. Mật khẩu tạm bắt buộc đổi ở lần đăng nhập đầu. | Quản trị | M |
| FR-IAM-06 | Tự động cấp tài khoản cho SV khi nhập học (username = mã SV, mật khẩu tạm), cấp hàng loạt theo khóa. | Quản trị, Phòng Đào tạo | M |
| FR-IAM-07 | Tạo, khóa, mở khóa tài khoản giảng viên và cán bộ. Gán vai trò. | Quản trị | M |
| FR-IAM-08 | Kiểm soát truy cập theo vai trò và theo dữ liệu (xem mục 8). Truy cập trái quyền trả về lỗi 403 và ghi nhật ký. | Hệ thống | M |
| FR-IAM-09 | Ghi nhật ký thao tác nhạy cảm: đăng nhập thất bại, đổi mật khẩu, sửa điểm, đổi trạng thái SV, ghi nhận thanh toán, miễn giảm, đổi cấu hình. Mỗi bản ghi gồm người thực hiện, hành động, đối tượng, thời điểm, giá trị trước và sau. | Hệ thống | M |
| FR-IAM-10 | Tra cứu nhật ký theo người, đối tượng, khoảng thời gian. Nhật ký không thể sửa hoặc xóa qua giao diện. | Quản trị | M |

### 3.2. Tổ chức đào tạo (module ORG)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-ORG-01 | Quản lý Khoa: thêm, sửa, ngừng hoạt động. Mã khoa duy nhất. | Phòng Đào tạo | M |
| FR-ORG-02 | Quản lý Ngành thuộc Khoa: mã, tên, tổng tín chỉ tối thiểu để tốt nghiệp, thời gian đào tạo chuẩn. | Phòng Đào tạo, Khoa | M |
| FR-ORG-03 | Quản lý CTĐT: gắn ngành, hệ và năm áp dụng. Mỗi (ngành, hệ, năm áp dụng) duy nhất. | Phòng Đào tạo, Khoa | M |
| FR-ORG-04 | Quản lý Khóa tuyển sinh (K21, K22…) với năm nhập học. | Phòng Đào tạo | M |
| FR-ORG-05 | Quản lý Lớp sinh hoạt: thuộc CTĐT và khóa, có tên cố vấn học tập. | Khoa | M |
| FR-ORG-06 | Xem cây tổ chức Khoa → Ngành → CTĐT → Khóa → Lớp → SV, kèm số SV ở mỗi nút. | Phòng Đào tạo, Khoa | S |
| FR-ORG-07 | Chính sách theo hệ (hạn mức tín chỉ mỗi kỳ, đơn giá, điều kiện tốt nghiệp) lấy từ bộ chính sách của hệ tương ứng. | Hệ thống | M |

### 3.3. Hồ sơ sinh viên (module STU)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-STU-01 | Tạo hồ sơ SV mới (nhập học) với đầy đủ nhóm thông tin tại mục 4.2. Mã SV sinh tự động, duy nhất, không đổi. | Phòng Đào tạo | M |
| FR-STU-02 | Nhập hàng loạt hồ sơ SV từ file CSV hoặc Excel. Hệ thống kiểm tra từng dòng, báo lỗi theo số dòng, chỉ nhập các dòng hợp lệ nếu người dùng chọn "bỏ qua dòng lỗi", hoặc hủy toàn bộ nếu chọn "tất cả hoặc không". | Phòng Đào tạo | M |
| FR-STU-03 | Kiểm tra điều kiện đầu vào theo hệ khi nhập học (ví dụ điểm đầu vào tối thiểu của hệ Chất lượng cao). Dòng không đạt bị từ chối kèm lý do. | Hệ thống | S |
| FR-STU-04 | Tìm kiếm, lọc, phân trang danh sách SV theo mã, họ tên, khoa, ngành, khóa, lớp, trạng thái. | Phòng Đào tạo, Khoa, CTSV | M |
| FR-STU-05 | Xem hồ sơ chi tiết. SV chỉ xem hồ sơ của mình. Khoa chỉ xem SV thuộc khoa mình. | Theo vai trò | M |
| FR-STU-06 | Cập nhật hồ sơ. SV chỉ sửa được email, số điện thoại, địa chỉ liên hệ và thông tin phụ huynh. Các trường khác do Phòng Đào tạo sửa, có ghi nhật ký. | SV, Phòng Đào tạo | M |
| FR-STU-07 | Chuyển trạng thái SV theo máy trạng thái (mục 3.3.1). Mọi chuyển trạng thái tạo bản ghi **biến động học tập** gồm số quyết định, lý do, từ ngày, đến ngày. | Phòng Đào tạo, CTSV | M |
| FR-STU-08 | Phân và đổi lớp sinh hoạt cho SV. Lịch sử đổi lớp được giữ. | Phòng Đào tạo | M |
| FR-STU-09 | Không xóa cứng SV. Hệ thống không cung cấp thao tác xóa hồ sơ SV đã có dữ liệu điểm, đăng ký hoặc học phí. | Hệ thống | M |
| FR-STU-10 | Phát hiện trùng khi tạo SV (cùng CCCD hoặc cùng họ tên và ngày sinh) và cảnh báo trước khi lưu. | Hệ thống | S |

#### 3.3.1. Máy trạng thái của sinh viên

| Từ \ Sang | Đang học | Bảo lưu | Đình chỉ | Thôi học | Buộc thôi học | Đã tốt nghiệp |
|---|---|---|---|---|---|---|
| **Đang học** | – | Có | Có | Có | Có | Có |
| **Bảo lưu** | Có (quay lại) | – | Không | Có | Không | Không |
| **Đình chỉ** | Có (hết hạn) | Không | – | Có | Có | Không |
| **Thôi học** | Không | Không | Không | – | Không | Không |
| **Buộc thôi học** | Không | Không | Không | Không | – | Không |
| **Đã tốt nghiệp** | Không | Không | Không | Không | Không | – |

Hành động bị chặn theo trạng thái: SV ở trạng thái khác "Đang học" không được đăng ký học phần. SV "Đã tốt nghiệp", "Thôi học", "Buộc thôi học" không đăng nhập vào chức năng đăng ký.

### 3.4. Học phần và chương trình đào tạo (module CUR)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-CUR-01 | Quản lý học phần: mã, tên (Việt, Anh), số tín chỉ (1–10), số tiết lý thuyết, số tiết thực hành, khoa phụ trách, loại, cờ "tính vào GPA" (GDQP, GDTC không tính). Mã duy nhất. | Phòng Đào tạo, Khoa | M |
| FR-CUR-02 | Khai báo quan hệ học phần: tiên quyết, học trước, song hành. Hệ thống từ chối quan hệ tạo vòng (A tiên quyết B, B tiên quyết A). | Khoa | M |
| FR-CUR-03 | Xây dựng khung CTĐT cho từng khóa: danh sách học phần, kỳ dự kiến, bắt buộc hay tự chọn, nhóm tự chọn với số tín chỉ tối thiểu của nhóm. | Khoa | M |
| FR-CUR-04 | Sao chép khung CTĐT của khóa trước sang khóa mới rồi chỉnh sửa. | Khoa | S |
| FR-CUR-05 | Xem tiến độ CTĐT của một SV: học phần đã đạt, đang học, còn thiếu, tín chỉ còn thiếu theo từng nhóm. | SV, Khoa, Phòng Đào tạo | M |
| FR-CUR-06 | Khung CTĐT đã có SV đăng ký học theo nó chỉ được sửa theo cách không làm đổi kết quả đã tích lũy. Mọi sửa đổi ghi nhật ký. | Hệ thống | S |

### 3.5. Tổ chức giảng dạy (module OFF)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-OFF-01 | Quản lý học kỳ: năm học, kỳ (1, 2, hè), ngày bắt đầu, kết thúc, hạn nhập điểm, hạn rút môn. Vòng đời học kỳ theo mục 3.5.1. | Phòng Đào tạo | M |
| FR-OFF-02 | Quản lý đợt đăng ký: học kỳ, nhóm khóa được phép đăng ký, thời điểm mở và đóng. Các đợt của cùng học kỳ không được chồng lấn cho cùng một khóa. | Phòng Đào tạo | M |
| FR-OFF-03 | Tạo LHP: học phần, học kỳ, sĩ số tối đa, sĩ số tối thiểu để mở lớp, giảng viên. Mã LHP duy nhất trong học kỳ. | Khoa | M |
| FR-OFF-04 | Sao chép danh sách LHP từ học kỳ cùng loại của năm trước, rồi chỉnh sửa. | Khoa | S |
| FR-OFF-05 | Khai báo lịch học của LHP (thứ, tiết bắt đầu, số tiết, phòng). Từ chối nếu **trùng phòng** hoặc **trùng giảng viên** trong cùng khung giờ và cùng học kỳ. | Khoa | M |
| FR-OFF-06 | Vòng đời LHP theo mục 3.5.2. Khi LHP bị hủy, các đăng ký của nó chuyển "Đã hủy" và học phí được tính lại. | Khoa, Phòng Đào tạo | M |
| FR-OFF-07 | Cuối đợt đăng ký, LHP dưới sĩ số tối thiểu được đưa vào danh sách đề nghị hủy cho Phòng Đào tạo quyết định. | Hệ thống | S |
| FR-OFF-08 | Tìm kiếm LHP theo học phần, khoa, giảng viên, ngày học, còn chỗ hay hết chỗ. | Mọi người dùng | M |
| FR-OFF-09 | Giảng viên xem danh sách LHP mình phụ trách và danh sách SV của từng lớp. | GV | M |
| FR-OFF-10 | Quản lý danh mục giảng viên và phòng học. | Khoa, Phòng Đào tạo | M |

#### 3.5.1. Vòng đời học kỳ
`Chuẩn bị → Đang đăng ký → Đang học → Chờ nhập điểm → Đã khóa điểm`. Chỉ chuyển tiến, mỗi bước do Phòng Đào tạo thực hiện. Điều kiện: chuyển sang "Đã khóa điểm" chỉ khi mọi LHP đã nộp điểm hoặc có lý do ngoại lệ được ghi.

#### 3.5.2. Vòng đời lớp học phần
`Dự kiến → Mở đăng ký → Đóng → Đang học → Kết thúc`, và từ `Dự kiến`, `Mở đăng ký`, `Đóng` có thể sang `Hủy`. Hành động theo trạng thái: chỉ "Mở đăng ký" nhận đăng ký mới. Chỉ "Đang học" và "Kết thúc" cho nhập điểm. "Hủy" không nhận thao tác nào ngoài xem.

### 3.6. Đăng ký học phần (module REG)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-REG-01 | SV đăng ký LHP khi đợt đăng ký của khóa mình đang mở. Mã SV lấy từ phiên đăng nhập, không cho nhập tay. | SV | M |
| FR-REG-02 | Mỗi lần đăng ký chạy qua **chuỗi kiểm tra** (mục 3.6.1). Nếu không đạt, từ chối và nêu **đầy đủ các lý do** vi phạm, không chỉ lý do đầu tiên. | Hệ thống | M |
| FR-REG-03 | Đăng ký phải **nguyên tử và đúng sĩ số**: không bao giờ có nhiều SV đăng ký hơn sĩ số tối đa, kể cả khi nhiều người đăng ký đồng thời vào chỗ cuối cùng. Một SV không thể đăng ký trùng cùng một LHP. | Hệ thống | M |
| FR-REG-04 | Hủy đăng ký trong thời gian đợt đăng ký còn mở. Chỗ trống được giải phóng ngay, học phí tính lại. | SV | M |
| FR-REG-05 | Rút học phần trong tuần thứ 2 của học kỳ chính (hạn do học kỳ quy định), với điều kiện tổng tín chỉ còn lại không thấp hơn mức tối thiểu của SV. HP hè và HP mở theo nguyện vọng không được rút. Học phần rút ghi nhận "Đã rút", không tính vào điểm. | SV | M |
| FR-REG-06 | SV xem kết quả đăng ký và thời khóa biểu cá nhân của học kỳ (theo thứ và tiết), kèm tổng tín chỉ và học phí tạm tính. | SV | M |
| FR-REG-07 | Phòng Đào tạo đăng ký hộ hoặc hủy hộ SV trong trường hợp ngoại lệ ngoài đợt. Có thể bỏ qua một số luật theo danh sách cho phép (ví dụ vượt hạn mức tín chỉ) kèm lý do bắt buộc. | Phòng Đào tạo | M |
| FR-REG-08 | Mỗi thao tác ngoại lệ của Phòng Đào tạo được ghi vào **lịch sử thao tác** và cho phép **hoàn tác** thao tác gần nhất còn hiệu lực. Hoàn tác phải kiểm tra lại tính hợp lệ (ví dụ chỗ đã hết). | Phòng Đào tạo | S |
| FR-REG-09 | SV đăng ký học lại hoặc cải thiện điểm cho học phần đã học. Loại đăng ký (học mới, học lại, cải thiện) do hệ thống tự xác định theo kết quả trước đó. | Hệ thống | M |
| FR-REG-10 | Danh sách SV của LHP có thể xuất ra file. | GV, Khoa, Phòng Đào tạo | S |
| FR-REG-11 | Khi đăng ký, hủy, rút thành công, hệ thống phát sự kiện miền để module học phí tính lại và module thông báo ghi nhận. | Hệ thống | M |

#### 3.6.1. Chuỗi kiểm tra đăng ký (Chain of Responsibility)
Thứ tự thực hiện và mỗi luật độc lập, thêm hoặc bỏ luật không sửa luật khác:

| # | Luật | Vi phạm khi |
|---|---|---|
| 1 | Trạng thái SV | SV không ở trạng thái "Đang học" |
| 2 | Đợt đăng ký | Đợt của khóa SV không mở tại thời điểm hiện tại |
| 3 | Trạng thái LHP | LHP không ở trạng thái "Mở đăng ký" |
| 4 | Trùng đăng ký | SV đã đăng ký đúng LHP này hoặc đã đăng ký LHP khác cùng học phần trong kỳ |
| 5 | Học phần thuộc CTĐT | HP không có trong khung CTĐT của SV (trừ học phần ngoài CTĐT được phép) **[xác nhận]** |
| 6 | Môn tiên quyết, học trước | Chưa đạt học phần tiên quyết, hoặc chưa học học phần học trước |
| 7 | Môn song hành | Chưa đăng ký hoặc chưa đạt học phần song hành |
| 8 | Trùng lịch | Lịch LHP chồng với LHP đã đăng ký của SV |
| 9 | Hạn mức tín chỉ | Tổng tín chỉ sau đăng ký vượt mức tối đa, hoặc (khi chốt đợt) dưới mức tối thiểu. Mức do hệ và tình trạng cảnh báo quyết định **[xác nhận]** |
| 10 | Công nợ | SV còn nợ học phí quá hạn của kỳ trước (nếu bật cấu hình) |
| 11 | Sĩ số | LHP đã đủ sĩ số tối đa (kiểm tra cuối cùng, có khóa, xem FR-REG-03) |

### 3.7. Điểm và kết quả học tập (module GRD)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-GRD-01 | Khai báo cấu trúc điểm của LHP: các thành phần (chuyên cần, giữa kỳ, thực hành, cuối kỳ) với trọng số. Tổng trọng số phải bằng 100%. Khai báo xong trước khi nhập điểm và không đổi khi đã có điểm. | GV, Khoa | M |
| FR-GRD-02 | GV nhập điểm thành phần (thang 10, một chữ số thập phân, từ 0 đến 10) cho từng SV trong LHP mình phụ trách. Hỗ trợ nhập hàng loạt từ file. | GV | M |
| FR-GRD-03 | Hệ thống tự tính điểm học phần theo trọng số, làm tròn một chữ số thập phân, quy đổi sang điểm chữ và thang 4 theo bảng cấu hình. | Hệ thống | M |
| FR-GRD-04 | Điểm có trạng thái `Nháp → Đã nộp → Đã khóa`. GV nộp điểm thì không sửa trực tiếp được. Phòng Đào tạo khóa điểm sau hạn nhập điểm. | GV, Phòng Đào tạo | M |
| FR-GRD-05 | Sửa điểm sau khi đã nộp hoặc khóa phải qua **yêu cầu sửa điểm** có lý do, được Phòng Đào tạo duyệt. Hệ thống lưu **ảnh chụp điểm trước khi sửa** để khôi phục. Mọi lần sửa ghi nhật ký. | GV, Phòng Đào tạo | M |
| FR-GRD-06 | Khôi phục điểm về một phiên bản đã lưu (hoàn tác sửa điểm) bởi Phòng Đào tạo, có ghi nhật ký. | Phòng Đào tạo | S |
| FR-GRD-07 | Hạn nhập điểm của học kỳ được áp dụng: quá hạn thì GV không nhập được, chỉ Phòng Đào tạo nhập hộ có lý do. | Hệ thống | M |
| FR-GRD-08 | Tính GPA học kỳ và GPA tích lũy (công thức mục 3.7.1). Cách xử lý học phần học lại hoặc cải thiện **chọn được** (điểm cao nhất, điểm mới nhất) qua cấu hình. | Hệ thống | M |
| FR-GRD-09 | Xếp loại học lực theo GPA học kỳ và tích lũy **[xác nhận bảng xếp loại]**. | Hệ thống | M |
| FR-GRD-10 | Cuối học kỳ sau khi khóa điểm, Phòng Đào tạo chạy **xét cảnh báo học vụ**. Hệ thống đưa ra danh sách SV vi phạm tiêu chí (ví dụ GPA học kỳ thấp, GPA tích lũy thấp, tín chỉ nợ vượt ngưỡng **[xác nhận]**) để Phòng Đào tạo duyệt. | Hệ thống, Phòng Đào tạo | M |
| FR-GRD-11 | Cảnh báo liên tiếp quá ngưỡng thì đề xuất **buộc thôi học**. Quyết định cuối cùng do Phòng Đào tạo, thực hiện qua FR-STU-07. | Phòng Đào tạo | M |
| FR-GRD-12 | SV xem bảng điểm từng học kỳ và toàn khóa, GPA, tín chỉ tích lũy, xếp loại, tình trạng cảnh báo. | SV | M |
| FR-GRD-13 | GV xem điểm của LHP mình phụ trách. Khoa xem điểm SV khoa mình. | GV, Khoa | M |
| FR-GRD-14 | Khi điểm được nộp hoặc sửa, phát sự kiện miền để thông báo SV và tính lại kết quả. | Hệ thống | M |

#### 3.7.1. Công thức
- Điểm học phần = Σ (điểm thành phần × trọng số).
- GPA = Σ (điểm hệ 4 × số tín chỉ) / Σ số tín chỉ, chỉ gồm học phần có cờ "tính vào GPA" và đã có điểm cuối.
- Học phần có điểm chữ F: không tích lũy tín chỉ, vẫn tính vào GPA.
- Học phần ngưỡng đạt: điểm chữ từ D trở lên là đạt **[xác nhận ngưỡng của trường]**.
- Học phần có điều kiện điểm liệt (ví dụ điểm thành phần dưới ngưỡng thì HP không đạt) theo khai báo của học phần **[xác nhận]**.

### 3.8. Học phí (module TUI)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-TUI-01 | Quản lý đơn giá tín chỉ theo (ngành, hệ, khóa) và hiệu lực theo năm học. | Tài chính | M |
| FR-TUI-02 | Tính khoản phải thu học kỳ của SV = Σ (tín chỉ × đơn giá) của các học phần đăng ký thành công, trừ miễn giảm. Tính lại tự động khi đăng ký, hủy, rút hoặc LHP bị hủy. | Hệ thống | M |
| FR-TUI-03 | Học phí tính theo chuỗi điều chỉnh: mức gốc, rồi các **khoản điều chỉnh** lần lượt (miễn giảm theo đối tượng, học bổng trừ học phí, phụ phí học lại, phụ phí quá hạn nếu có **[xác nhận]**). Thêm loại điều chỉnh mới không sửa cách tính mức gốc. Bảng kê hiển thị từng bước. | Hệ thống | M |
| FR-TUI-04 | Quản lý miễn giảm: loại, tỷ lệ hoặc số tiền, căn cứ, hiệu lực, gán cho SV. | Tài chính, CTSV | M |
| FR-TUI-05 | Ghi nhận thanh toán thủ công: số tiền, hình thức (tiền mặt, chuyển khoản), ngày, số chứng từ. Thanh toán không sửa, muốn đính chính thì tạo bút toán điều chỉnh. | Tài chính | M |
| FR-TUI-06 | Tính công nợ SV: phải thu trừ đã thu, trạng thái `Đã đủ`, `Còn nợ`, `Quá hạn` theo hạn nộp. | Hệ thống | M |
| FR-TUI-07 | SV xem bảng kê học phí, đã nộp, còn nợ của từng học kỳ. | SV | M |
| FR-TUI-08 | Danh sách SV còn nợ theo khoa, khóa, học kỳ cho cán bộ tài chính. Dùng cho luật công nợ (FR-REG-02 luật 10) và điều kiện tốt nghiệp. | Tài chính | M |
| FR-TUI-09 | Khi khoản phải thu giảm dưới số đã nộp, phần thừa ghi nhận là dư, chuyển sang kỳ sau hoặc hoàn trả (xử lý thủ công ngoài hệ thống). | Hệ thống | S |

### 3.9. Rèn luyện, học bổng, kỷ luật (module SAF)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-SAF-01 | Mở đợt đánh giá rèn luyện theo học kỳ. SV tự chấm theo bộ tiêu chí. | CTSV, SV | M |
| FR-SAF-02 | Quy trình duyệt rèn luyện bốn cấp: SV tự đánh giá → lớp → Khoa → Phòng CTSV. Mỗi cấp có thể điều chỉnh điểm kèm lý do. Xếp loại theo thang 100 **[xác nhận]**. | SV, Khoa, CTSV | M |
| FR-SAF-03 | Cấu hình chương trình học bổng khuyến khích học tập theo học kỳ: điều kiện (GPA học kỳ tối thiểu, rèn luyện tối thiểu, không kỷ luật, tín chỉ tối thiểu), mức theo xếp loại, chỉ tiêu. | CTSV | M |
| FR-SAF-04 | Xét học bổng: hệ thống lập danh sách đạt điều kiện, xếp theo thứ tự ưu tiên cấu hình, CTSV duyệt. Học bổng được duyệt tạo khoản điều chỉnh học phí hoặc ghi nhận chi theo cấu hình. | Hệ thống, CTSV | M |
| FR-SAF-05 | Ghi nhận kỷ luật: hình thức (khiển trách, cảnh cáo, đình chỉ, buộc thôi học), lý do, thời hạn, số quyết định. | CTSV | M |
| FR-SAF-06 | Kỷ luật đình chỉ hoặc buộc thôi học tự động đề nghị chuyển trạng thái SV tương ứng. | Hệ thống | M |
| FR-SAF-07 | Kỷ luật ảnh hưởng đến xét học bổng và xếp loại tốt nghiệp theo quy tắc cấu hình. | Hệ thống | S |
| FR-SAF-08 | SV xem điểm rèn luyện, học bổng, kỷ luật của mình. | SV | M |

### 3.10. Xét tốt nghiệp (module GRA)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-GRA-01 | Kiểm tra điều kiện tốt nghiệp của SV theo khung chung gồm các bước: đủ tổng tín chỉ, đủ tín chỉ bắt buộc, đủ nhóm tự chọn, GPA tích lũy tối thiểu 2.0, chuẩn đầu ra ngoại ngữ **[xác nhận]**, chứng chỉ GDQP và GDTC, không bị kỷ luật đình chỉ trong thời hạn, không nợ học phí. Một số bước có biến thể theo hệ. Kết quả liệt kê từng điều kiện đạt hay không và lý do. | Hệ thống | M |
| FR-GRA-02 | SV nộp hồ sơ xét tốt nghiệp khi đã được xác nhận đủ điều kiện sơ bộ. Hồ sơ có vòng đời theo mục 3.10.1. | SV | M |
| FR-GRA-03 | Duyệt hồ sơ liên phòng: Phòng Đào tạo (học vụ), Tài chính (công nợ), CTSV (kỷ luật), Khoa (xác nhận chuyên môn). Hồ sơ chỉ chuyển sang "Đã duyệt" khi tất cả bên cùng xác nhận. Một bên từ chối thì hồ sơ về "Bị từ chối" kèm lý do và thông báo các bên còn lại. | Các phòng | M |
| FR-GRA-04 | SV bị từ chối được sửa và nộp lại, hồ sơ quay về "Hoàn thiện". Mỗi lần nộp lại ghi vào lịch sử. | SV | M |
| FR-GRA-05 | Phòng Đào tạo lập danh sách đề nghị tốt nghiệp theo đợt, xếp loại tốt nghiệp theo GPA tích lũy (Xuất sắc, Giỏi, Khá, Trung bình **[xác nhận]**), áp dụng quy tắc hạ bậc nếu có kỷ luật hoặc vượt ngưỡng học lại. | Phòng Đào tạo | M |
| FR-GRA-06 | Ra quyết định tốt nghiệp: ghi số quyết định, ngày, rồi chuyển trạng thái SV sang "Đã tốt nghiệp". Không thể hoàn tác sau khi đã ra quyết định. | Phòng Đào tạo | M |
| FR-GRA-07 | SV xem tiến độ hồ sơ và kết quả xét. | SV | M |

#### 3.10.1. Vòng đời hồ sơ tốt nghiệp
`Nháp → Hoàn thiện → Đã nộp → Đang xét duyệt → Đã duyệt → Có quyết định`. Từ "Đang xét duyệt" có thể sang "Bị từ chối", rồi về "Hoàn thiện". Mỗi trạng thái chỉ cho phép một số hành động (ví dụ "Nháp" chỉ cho hoàn thiện, "Đã nộp" chỉ cho tiếp nhận xét duyệt, "Có quyết định" không cho sửa).

### 3.11. Thông báo trong hệ thống (module NTF)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-NTF-01 | Tự sinh thông báo khi xảy ra sự kiện: có điểm mới hoặc điểm bị sửa, mở hoặc đóng đợt đăng ký, đăng ký thành công hoặc bị từ chối, LHP bị hủy, nợ học phí, cảnh báo học vụ, thay đổi trạng thái, kết quả xét học bổng và tốt nghiệp. | Hệ thống | M |
| FR-NTF-02 | Mỗi người dùng xem danh sách thông báo, số chưa đọc, đánh dấu đã đọc. | Mọi người dùng | M |
| FR-NTF-03 | Người dùng bật hoặc tắt từng loại thông báo không bắt buộc. Thông báo bắt buộc (điểm, cảnh báo học vụ, nợ học phí) không tắt được. | Mọi người dùng | S |
| FR-NTF-04 | Phòng Đào tạo gửi thông báo chung đến một nhóm (theo khoa, khóa, lớp). | Phòng Đào tạo, Khoa | S |
| FR-NTF-05 | Thêm loại thông báo hoặc người nhận mới không đòi hỏi sửa module phát sinh sự kiện. | Hệ thống | M |

### 3.12. Thống kê và báo cáo (module RPT)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-RPT-01 | Thống kê số SV theo khoa, ngành, khóa, lớp, trạng thái. | Phòng Đào tạo, Khoa | M |
| FR-RPT-02 | Phân bố học lực và tỷ lệ cảnh báo theo học kỳ, khoa, khóa. | Phòng Đào tạo, Khoa | S |
| FR-RPT-03 | Thống kê sĩ số, tỷ lệ lấp đầy LHP theo học kỳ. | Phòng Đào tạo, Khoa | S |
| FR-RPT-04 | Thống kê thu học phí, công nợ theo học kỳ, khoa, khóa. | Tài chính | S |
| FR-RPT-05 | Xuất báo cáo ra nhiều định dạng (CSV, Excel, PDF). Loại báo cáo và định dạng xuất độc lập nhau, thêm định dạng mới không sửa loại báo cáo. | Người dùng có quyền | S |
| FR-RPT-06 | Báo cáo lớn (hàng nghìn dòng) chạy không làm chậm các chức năng khác và không nạp trùng lặp thông tin dùng chung (lớp, CTĐT). | Hệ thống | C |

### 3.13. Cấu hình hệ thống (module CFG)

| Mã | Yêu cầu | Tác nhân | Ưu tiên |
|---|---|---|---|
| FR-CFG-01 | Quản lý tham số cấu hình tại mục 9: bảng quy đổi điểm, bảng xếp loại, hạn mức tín chỉ, tiêu chí cảnh báo, chính sách học lại, số lần đăng nhập sai, các cờ bật tắt luật. | Quản trị, Phòng Đào tạo | M |
| FR-CFG-02 | Mỗi thay đổi tham số có hiệu lực từ một học kỳ nhất định, không ảnh hưởng kết quả đã khóa. Thay đổi ghi nhật ký. | Hệ thống | M |
| FR-CFG-03 | Cấu hình được nạp một lần, dùng thống nhất trong toàn hệ thống, và làm mới khi có thay đổi. | Hệ thống | S |

---

## 4. YÊU CẦU DỮ LIỆU

### 4.1. Mô hình khái niệm

```mermaid
erDiagram
    KHOA ||--o{ NGANH : co
    NGANH ||--o{ CHUONG_TRINH_DT : co
    CHUONG_TRINH_DT ||--o{ LOP_SINH_HOAT : co
    KHOA_TUYEN_SINH ||--o{ LOP_SINH_HOAT : co
    LOP_SINH_HOAT ||--o{ SINH_VIEN : gom
    SINH_VIEN ||--o{ BIEN_DONG : co
    CHUONG_TRINH_DT ||--o{ KHUNG_CTDT : co
    KHOA_TUYEN_SINH ||--o{ KHUNG_CTDT : ap_dung
    HOC_PHAN ||--o{ KHUNG_CTDT_HP : thuoc
    KHUNG_CTDT ||--o{ KHUNG_CTDT_HP : gom
    HOC_PHAN ||--o{ QUAN_HE_HP : co
    HOC_KY ||--o{ DOT_DANG_KY : co
    HOC_KY ||--o{ LOP_HOC_PHAN : mo
    HOC_PHAN ||--o{ LOP_HOC_PHAN : cua
    GIANG_VIEN ||--o{ LOP_HOC_PHAN : day
    LOP_HOC_PHAN ||--o{ LICH_HOC : co
    PHONG_HOC ||--o{ LICH_HOC : dung
    SINH_VIEN ||--o{ DANG_KY_HP : thuc_hien
    LOP_HOC_PHAN ||--o{ DANG_KY_HP : nhan
    LOP_HOC_PHAN ||--o{ THANH_PHAN_DIEM : khai_bao
    DANG_KY_HP ||--o{ DIEM_THANH_PHAN : co
    THANH_PHAN_DIEM ||--o{ DIEM_THANH_PHAN : cho
    DANG_KY_HP ||--o{ LICH_SU_SUA_DIEM : ghi
    SINH_VIEN ||--o{ KHOAN_PHAI_THU : co
    KHOAN_PHAI_THU ||--o{ THANH_TOAN : duoc_tra
    KHOAN_PHAI_THU ||--o{ DIEU_CHINH_HOC_PHI : co
    SINH_VIEN ||--o{ DIEM_REN_LUYEN : co
    SINH_VIEN ||--o{ KY_LUAT : co
    SINH_VIEN ||--o{ HOC_BONG_DUOC_XET : co
    SINH_VIEN ||--o| HO_SO_TOT_NGHIEP : nop
    TAI_KHOAN ||--o| SINH_VIEN : lien_ket
    TAI_KHOAN ||--o{ NHAT_KY : tao
    TAI_KHOAN ||--o{ THONG_BAO : nhan
```

### 4.2. Từ điển dữ liệu chính

**SINH_VIEN**

| Trường | Kiểu | Ràng buộc |
|---|---|---|
| ma_sv | chuỗi | Khóa chính, duy nhất, bất biến, sinh tự động |
| ho_ten | chuỗi | Bắt buộc, tối đa 100 ký tự |
| ngay_sinh | ngày | Bắt buộc, SV từ 16 đến 60 tuổi khi nhập học |
| gioi_tinh | liệt kê | Nam, Nữ, Khác |
| noi_sinh, dan_toc, quoc_tich | chuỗi | |
| cccd | chuỗi | 12 chữ số, duy nhất trong SV còn hiệu lực, hiển thị che một phần với vai trò không cần thiết |
| email | chuỗi | Hợp lệ, duy nhất |
| so_dien_thoai | chuỗi | 10 chữ số |
| dia_chi_thuong_tru, dia_chi_lien_he | chuỗi | |
| ten_phu_huynh, sdt_phu_huynh | chuỗi | |
| phuong_thuc_xet_tuyen | liệt kê | Thi THPT, Học bạ, Đánh giá năng lực, Tuyển thẳng |
| diem_dau_vao | số | 0 đến 30 |
| khu_vuc_uu_tien | liệt kê | KV1, KV2-NT, KV2, KV3 |
| doi_tuong_uu_tien | liệt kê | Không, 01 đến 07 |
| ngay_nhap_hoc | ngày | Bắt buộc |
| ma_nganh, ma_ctdt, ma_khoa_tuyen_sinh, ma_lop | khóa ngoại | Bắt buộc |
| trang_thai | liệt kê | Đang học, Bảo lưu, Đình chỉ, Thôi học, Buộc thôi học, Đã tốt nghiệp |

**HOC_PHAN:** ma_hp (duy nhất), ten_hp, ten_hp_en, so_tin_chi (1–10), so_tiet_lt, so_tiet_th, ma_khoa, loai (Đại cương, Cơ sở ngành, Chuyên ngành, Tự chọn, Đồ án, Thực tập), tinh_vao_gpa (đúng/sai), ngung_su_dung.

**LOP_HOC_PHAN:** ma_lhp (duy nhất trong học kỳ), ma_hp, ma_hoc_ky, si_so_toi_da (≥ sĩ số tối thiểu), si_so_toi_thieu, si_so_hien_tai (suy ra từ đăng ký, không nhập tay), ma_gv, trang_thai (Dự kiến, Mở đăng ký, Đóng, Đang học, Kết thúc, Hủy).

**DANG_KY_HP:** ma_sv, ma_lhp (cặp duy nhất), thoi_diem, loai (Học mới, Học lại, Cải thiện), trang_thai (Thành công, Đã hủy, Đã rút, Bị từ chối), nguoi_thuc_hien, la_ngoai_le, ly_do_ngoai_le.

**DIEM_THANH_PHAN:** ma_dang_ky, ma_thanh_phan, diem (0–10, một chữ số thập phân), trang_thai (Nháp, Đã nộp, Đã khóa). **DANG_KY_HP** giữ điểm tổng kết hệ 10, điểm chữ, điểm hệ 4, đạt hay không.

**KHOAN_PHAI_THU:** ma_sv, ma_hoc_ky, so_tin_chi, hoc_phi_goc, tong_dieu_chinh, phai_thu, han_nop, trang_thai. **DIEU_CHINH_HOC_PHI:** loai (Miễn giảm, Học bổng, Phụ phí học lại, Khác), so_tien (âm hoặc dương), can_cu, thu_tu. **THANH_TOAN:** so_tien (> 0), hinh_thuc, ngay, so_chung_tu, nguoi_ghi.

**HO_SO_TOT_NGHIEP:** ma_sv, trang_thai, ket_qua_kiem_tra (từng điều kiện đạt hay không), xac_nhan_dao_tao, xac_nhan_tai_chinh, xac_nhan_ctsv, xac_nhan_khoa, xep_loai, so_quyet_dinh, ngay_quyet_dinh.

**TAI_KHOAN:** ten_dang_nhap (duy nhất), mat_khau_bam (Argon2 hoặc bcrypt), vai_tro, ma_doi_tuong (SV hoặc GV), trang_thai, lan_dang_nhap_cuoi, so_lan_sai, phai_doi_mat_khau.

**NHAT_KY:** ma_tai_khoan, hanh_dong, loai_doi_tuong, ma_doi_tuong, thoi_diem, gia_tri_truoc, gia_tri_sau, dia_chi_ip.

### 4.3. Ràng buộc toàn vẹn
- RB-1. Cặp (ma_sv, ma_lhp) duy nhất trong DANG_KY_HP có trạng thái "Thành công".
- RB-2. si_so_hien_tai ≤ si_so_toi_da luôn đúng, kể cả khi đồng thời.
- RB-3. Tổng trọng số các thành phần điểm của một LHP bằng 100%.
- RB-4. Không xóa cứng dòng liên quan đến SV, đăng ký, điểm, học phí, nhật ký. Dùng cờ trạng thái.
- RB-5. Thanh toán và nhật ký chỉ thêm, không sửa, không xóa.
- RB-6. Quan hệ học phần không tạo vòng.
- RB-7. Mỗi SV tại một thời điểm có đúng một lớp sinh hoạt, một CTĐT.

---

## 5. YÊU CẦU PHI CHỨC NĂNG

### 5.1. Hiệu năng

| Mã | Yêu cầu |
|---|---|
| NFR-PERF-01 | Tra cứu và hiển thị danh sách (SV, LHP, thông báo) có phân trang: 95% yêu cầu dưới 2 giây với 15.000 SV. |
| NFR-PERF-02 | Một yêu cầu đăng ký học phần (gồm chuỗi kiểm tra) phản hồi dưới 1 giây ở 95% yêu cầu khi 500 người dùng đồng thời. |
| NFR-PERF-03 | Hệ thống chịu được đỉnh 1.500 người dùng cùng đăng nhập khi mở đợt đăng ký **[ước tính, cần kiểm chứng]**, không mất yêu cầu. |
| NFR-PERF-04 | Nhập hàng loạt 3.000 hồ sơ SV hoàn tất dưới 2 phút. |
| NFR-PERF-05 | Tính lại GPA toàn trường sau khóa điểm hoàn tất dưới 10 phút. |
| NFR-PERF-06 | Xuất báo cáo 15.000 dòng dưới 30 giây, chạy nền, không chặn người dùng khác. |

### 5.2. Tính đúng đắn và toàn vẹn dữ liệu

| Mã | Yêu cầu |
|---|---|
| NFR-DATA-01 | Đăng ký học phần không bao giờ vượt sĩ số, không bao giờ trùng. Kiểm chứng bằng kiểm thử đồng thời (ít nhất 200 luồng cùng đăng ký 10 chỗ cuối, kết quả đúng 10). |
| NFR-DATA-02 | Mọi thao tác nhiều bước (đăng ký + tính học phí; nộp điểm + tính kết quả) hoặc thành công hoàn toàn hoặc không thay đổi gì. |
| NFR-DATA-03 | Số liệu tiền, điểm, GPA dùng kiểu số thập phân chính xác, không dùng số thực dấu phẩy động. |
| NFR-DATA-04 | Sao lưu CSDL tự động hằng ngày, giữ 30 ngày. Khôi phục thử mỗi học kỳ. Mục tiêu mất dữ liệu tối đa 24 giờ. |

### 5.3. Bảo mật

| Mã | Yêu cầu |
|---|---|
| NFR-SEC-01 | Mật khẩu băm bằng Argon2 hoặc bcrypt có muối (Spring Security `PasswordEncoder`). Không lưu mật khẩu rõ. Không dùng SHA-256 trần như bản SV-MVC. |
| NFR-SEC-02 | Toàn bộ truyền tải qua HTTPS. |
| NFR-SEC-03 | Kiểm soát truy cập thực hiện ở phía máy chủ cho mọi yêu cầu, theo vai trò và theo dữ liệu. Không tin dữ liệu từ giao diện (ví dụ mã SV trong yêu cầu đăng ký). |
| NFR-SEC-04 | Chống các lỗi phổ biến: SQL injection (truy vấn tham số hóa), XSS (mã hóa đầu ra), CSRF (token), brute force (khóa tạm). |
| NFR-SEC-05 | Dữ liệu cá nhân nhạy cảm (CCCD, SĐT, địa chỉ) chỉ hiển thị cho vai trò cần thiết. Truy cập hàng loạt dữ liệu này ghi nhật ký. |
| NFR-SEC-06 | Nhật ký thao tác giữ tối thiểu 5 năm **[xác nhận]** và chống sửa xóa. |

### 5.4. Tính sẵn sàng và tin cậy

| Mã | Yêu cầu |
|---|---|
| NFR-AVA-01 | Khả dụng 99% trong giờ hành chính, 99,5% trong các khung giờ đợt đăng ký. |
| NFR-AVA-02 | Lỗi một sự kiện phụ (tạo thông báo) không làm thất bại giao dịch chính (đăng ký, nhập điểm). Sự kiện lỗi được ghi lại và thử lại. |
| NFR-AVA-03 | Mọi lỗi trả về thông báo tiếng Việt dễ hiểu, không lộ chi tiết kỹ thuật. |

### 5.5. Khả năng sử dụng
- NFR-USE-01. SV hoàn thành đăng ký một học phần trong không quá 5 thao tác từ trang chủ.
- NFR-USE-02. Giao diện dùng được trên máy tính và điện thoại (đáp ứng nhiều kích thước màn hình).
- NFR-USE-03. Thông báo lỗi khi đăng ký nêu đủ mọi lý do vi phạm và cách khắc phục.

### 5.6. Khả năng bảo trì và mở rộng

| Mã | Yêu cầu |
|---|---|
| NFR-MNT-01 | Mã nguồn tổ chức theo module, mỗi module có bốn tầng (domain, application, infrastructure, interface). Tầng domain không phụ thuộc framework web hay CSDL. |
| NFR-MNT-02 | Module chỉ gọi nhau qua giao diện công khai hoặc sự kiện miền. Công cụ kiểm tra phụ thuộc chạy tự động, phát hiện vòng phụ thuộc và truy cập chéo. |
| NFR-MNT-03 | Thêm mới một luật đăng ký, một thuật toán tính GPA, một loại điều chỉnh học phí, một định dạng xuất báo cáo, một loại thông báo, hoặc một hệ đào tạo mới chỉ cần thêm lớp mới, không sửa lớp có sẵn (nguyên lý Open/Closed). |
| NFR-MNT-04 | Độ phủ kiểm thử đơn vị của tầng domain tối thiểu 80%. Có kiểm thử tích hợp cho các luồng: đăng ký, nhập và khóa điểm, tính học phí, xét tốt nghiệp. |
| NFR-MNT-05 | Thay đổi cấu trúc CSDL qua migration có phiên bản (Flyway), chạy lại được. |

### 5.7. Tính chuyển đổi dữ liệu
- NFR-MIG-01. Cung cấp công cụ nhập danh sách SV, học phần, CTĐT từ CSV hoặc Excel theo mẫu. Có file mẫu và hướng dẫn.
- NFR-MIG-02. Dữ liệu nhập được kiểm tra trước, báo lỗi theo dòng.

---

## 6. YÊU CẦU GIAO DIỆN

### 6.1. Giao diện người dùng (web)

| Phân hệ giao diện | Màn hình chính |
|---|---|
| Chung | Đăng nhập, đổi mật khẩu, trang chủ theo vai trò, trung tâm thông báo |
| Sinh viên | Hồ sơ cá nhân, đăng ký học phần (tìm LHP, giỏ đăng ký, thời khóa biểu), bảng điểm, tiến độ CTĐT, học phí, rèn luyện, học bổng, hồ sơ tốt nghiệp |
| Giảng viên | Danh sách lớp phụ trách, danh sách SV lớp, nhập điểm (bảng nhập, nhập từ file), yêu cầu sửa điểm |
| Khoa | Quản lý học phần và khung CTĐT, mở LHP, lịch học, phân công GV, duyệt rèn luyện, thống kê khoa |
| Phòng Đào tạo | Học kỳ và đợt đăng ký, nhập hồ sơ SV (đơn lẻ và hàng loạt), trạng thái SV, đăng ký ngoại lệ, khóa điểm, duyệt sửa điểm, cảnh báo học vụ, xét tốt nghiệp |
| CTSV và Tài chính | Rèn luyện, học bổng, kỷ luật; đơn giá, phải thu, ghi nhận thanh toán, miễn giảm, công nợ |
| Quản trị | Tài khoản, vai trò, cấu hình tham số, nhật ký |

### 6.2. Giao diện phần mềm
- Giao diện lập trình REST nội bộ giữa trình duyệt và máy chủ, dữ liệu dạng JSON.
- CSDL PostgreSQL.
- Không có giao diện với hệ thống ngoài.

### 6.3. Giao diện file
- Nhập: CSV (UTF-8) và Excel (.xlsx) cho hồ sơ SV, học phần, khung CTĐT, điểm LHP.
- Xuất: CSV, Excel, PDF cho báo cáo và danh sách.

---

## 7. RÀNG BUỘC KIẾN TRÚC VÀ TRUY VẾT DESIGN PATTERN

Kiến trúc: Modular Monolith kết hợp DDD, mỗi module theo Hexagonal (chi tiết ở `KIEN_TRUC.md`). Bảng sau gắn yêu cầu với pattern, dùng để thiết kế và để kiểm tra mỗi pattern được dùng đúng chỗ.

| Pattern | Yêu cầu liên quan | Vấn đề giải quyết | Mức |
|---|---|---|---|
| Chain of Responsibility | FR-REG-02, mục 3.6.1 | 11 luật kiểm tra, thêm bớt luật độc lập | M |
| Strategy | FR-GRD-03, 08, 09 | Bảng quy đổi điểm, cách xử lý học lại, bảng xếp loại thay đổi theo cấu hình | M |
| State | FR-STU-07, FR-OFF-01, 06, FR-GRA-02..04, FR-GRD-04 | Hành vi phụ thuộc trạng thái, chặn hành động sai trạng thái | M |
| Observer | FR-REG-11, FR-GRD-14, FR-NTF-01, 05 | Một sự kiện kích hoạt thông báo, tính lại học phí, ghi log mà không gắn chặt module | M |
| Command | FR-REG-07, 08 | Thao tác ngoại lệ có lịch sử và hoàn tác | M |
| Memento | FR-GRD-05, 06 | Chụp và khôi phục điểm trước khi sửa | S |
| Template Method | FR-GRA-01, FR-GRA-05 | Khung xét tốt nghiệp chung, bước biến thể theo hệ | M |
| Abstract Factory | FR-ORG-07 | Bộ chính sách đồng bộ theo hệ (hạn mức tín chỉ, đơn giá, điều kiện tốt nghiệp) | M |
| Factory Method | FR-STU-01, 03 | Tạo hồ sơ SV theo hệ, kiểm tra điều kiện đầu vào riêng | S |
| Builder | FR-STU-02 | Dựng hồ sơ SV nhiều nhóm trường từ dữ liệu file | S |
| Prototype | FR-CUR-04, FR-OFF-04 | Sao chép khung CTĐT và danh sách LHP | S |
| Adapter | FR-STU-02, 6.3 | Đọc CSV và Excel qua cùng một giao diện nguồn dữ liệu | S |
| Bridge | FR-RPT-05 | Loại báo cáo × định dạng xuất độc lập | S |
| Composite | FR-ORG-06, FR-RPT-01 | Cây tổ chức, thống kê gộp theo nút | S |
| Decorator | FR-TUI-02, 03 | Học phí gốc cộng chuỗi điều chỉnh | M |
| Facade | FR-REG-01..05, FR-GRA-01..03 | Một điểm vào cho quy trình nhiều bước | M |
| Proxy | FR-IAM-08, NFR-SEC-03, mục 8 | Kiểm tra quyền theo dữ liệu trước dịch vụ thật | M |
| Mediator | FR-GRA-03 | Điều phối xác nhận liên phòng ban | S |
| Singleton | FR-CFG-03 | Bộ đọc cấu hình dùng chung | S |
| Iterator | FR-STU-04, FR-ORG-06 | Duyệt phân trang, duyệt cây | C |
| Flyweight | FR-RPT-06 | Dùng chung thông tin lớp, CTĐT khi nạp hàng loạt | C |

---

## 8. MA TRẬN PHÂN QUYỀN

Ký hiệu: **X** xem, **T** thêm, **S** sửa, **D** duyệt, **N** nhập, `–` không có quyền. "Của mình" là dữ liệu của chính người dùng. "Khoa" là dữ liệu thuộc khoa người dùng.

| Chức năng | SV | GV | Khoa | Đào tạo | CTSV và Tài chính | Quản trị |
|---|---|---|---|---|---|---|
| Hồ sơ SV | X S(giới hạn) của mình | X SV lớp mình dạy (họ tên, mã, lớp) | X Khoa | X T S | X | X |
| Trạng thái SV | – | – | – | S | S (kỷ luật) | – |
| Học phần, khung CTĐT | X | X | T S Khoa | T S | – | – |
| Học kỳ, đợt đăng ký | X | X | X | T S | – | – |
| LHP, lịch học | X | X (của mình) | T S Khoa | T S | – | – |
| Đăng ký học phần | T của mình | – | X Khoa | T hộ (ngoại lệ) | – | – |
| Nhập điểm | X của mình | N lớp mình | X Khoa | N hộ, khóa điểm | – | – |
| Duyệt sửa điểm | – | Yêu cầu | – | D | – | – |
| Học phí | X của mình | – | – | X | T S (tài chính) | – |
| Thanh toán, miễn giảm | – | – | – | – | N | – |
| Rèn luyện | N tự đánh giá, X của mình | – | D cấp khoa | X | D cấp trường | – |
| Học bổng, kỷ luật | X của mình | – | X Khoa | X | T D | – |
| Hồ sơ tốt nghiệp | T của mình | – | D (xác nhận khoa) | D, quyết định | D (tài chính, CTSV) | – |
| Báo cáo | – | – | X Khoa | X | X (phần của mình) | X |
| Tài khoản, cấu hình, nhật ký | S mật khẩu của mình | S mật khẩu của mình | – | – | – | T S X |

---

## 9. THAM SỐ CẤU HÌNH

| Tham số | Giá trị mặc định | Ghi chú |
|---|---|---|
| Bảng quy đổi điểm 10 → chữ → hệ 4 | A 8.5–10 (4.0); B+ 8.0–8.4 (3.5); B 7.0–7.9 (3.0); C+ 6.5–6.9 (2.5); C 5.5–6.4 (2.0); D+ 5.0–5.4 (1.5); D 4.0–4.9 (1.0); F dưới 4.0 (0) | **[xác nhận]** |
| Điểm chữ tối thiểu để đạt | D | **[xác nhận]** |
| Xếp loại học lực theo GPA | Xuất sắc 3.60–4.00; Giỏi 3.20–3.59; Khá 2.50–3.19; Trung bình 2.00–2.49; Yếu dưới 2.00 | **[xác nhận]** |
| Xếp loại tốt nghiệp | Như trên, hạ một bậc nếu kỷ luật hoặc học lại quá ngưỡng | **[xác nhận]** |
| Hạn mức tín chỉ mỗi kỳ chính | Tối thiểu 14, tối đa 25 (theo hệ) | **[xác nhận]** |
| Hạn mức khi đang cảnh báo học vụ | Tối đa 14 | **[xác nhận]** |
| Hạn mức kỳ hè | Tối đa 8 | **[xác nhận]** |
| Hạn rút học phần | Hết tuần 2 của học kỳ chính | Theo thông tin trường |
| Chính sách học lại tính GPA | Điểm cao nhất | **[xác nhận]** |
| Tiêu chí cảnh báo học vụ | GPA học kỳ dưới 1.0 (kỳ đầu) hoặc dưới 1.2 (các kỳ sau); GPA tích lũy dưới mức theo năm học; tín chỉ nợ vượt 24 | **[xác nhận]** |
| Số lần cảnh báo liên tiếp dẫn đến buộc thôi học | 2 | **[xác nhận]** |
| Xếp loại rèn luyện | Xuất sắc 90–100; Tốt 80–89; Khá 65–79; Trung bình 50–64; Yếu 35–49; Kém dưới 35 | **[xác nhận]** |
| Điều kiện tốt nghiệp | GPA tích lũy ≥ 2.00; đủ tín chỉ theo CTĐT; chuẩn ngoại ngữ; GDQP và GDTC | **[xác nhận]** |
| Số lần đăng nhập sai tối đa | 5, khóa 15 phút | |
| Thời gian hết phiên | 30 phút | |
| Bật luật công nợ khi đăng ký | Bật | **[xác nhận]** |
| Học phần học lại có tính phí | Có | **[xác nhận]** |

---

## 10. ĐIỂM CÒN MỞ

| # | Nội dung | Ảnh hưởng | Người quyết |
|---|---|---|---|
| 1 | Tất cả mục đánh dấu **[xác nhận]**: đối chiếu với Quyết định 2244/QĐ-ĐHBK | Giá trị cấu hình, không đổi kiến trúc | Chủ dự án |
| 2 | Danh sách khoa và hệ đào tạo chính thức của trường | Dữ liệu danh mục ban đầu | Chủ dự án |
| 3 | Học phần ngoài CTĐT có được đăng ký không | Luật 5 của chuỗi kiểm tra | Chủ dự án |
| 4 | Phụ phí học lại và phụ phí quá hạn có áp dụng không | Các loại điều chỉnh học phí | Chủ dự án |
| 5 | Chuẩn đầu ra ngoại ngữ và tin học: lưu kết quả thế nào (nhập thủ công chứng chỉ?) | Điều kiện tốt nghiệp | Chủ dự án |
| 6 | Giao diện: Thymeleaf (máy chủ sinh trang) hay ứng dụng một trang gọi REST API | Công nghệ giao diện | Nhóm phát triển |
| 7 | Thời gian lưu nhật ký thực tế | NFR-SEC-06 | Chủ dự án |

---

## PHỤ LỤC A. TÓM TẮT SỐ LƯỢNG YÊU CẦU

| Module | Số FR |
|---|---|
| IAM | 10 |
| ORG | 7 |
| STU | 10 |
| CUR | 6 |
| OFF | 10 |
| REG | 11 |
| GRD | 14 |
| TUI | 9 |
| SAF | 8 |
| GRA | 7 |
| NTF | 5 |
| RPT | 6 |
| CFG | 3 |
| **Tổng** | **106** |

## PHỤ LỤC B. SO SÁNH VỚI SV-MVC HIỆN TẠI

| Hạng mục | SV-MVC | Hệ thống mới |
|---|---|---|
| Giao diện | Console | Web |
| Vai trò | ADMIN, STUDENT | 6 vai trò, phân quyền theo dữ liệu |
| Mật khẩu | SHA-256 không muối | Argon2 hoặc bcrypt |
| Đăng ký học phần | Chỉ kiểm tra SV và lớp tồn tại | 11 luật, nguyên tử, đúng sĩ số |
| Xóa SV | Xóa cứng | Chỉ đổi trạng thái |
| Mã SV khi đăng ký | Nhập tay | Lấy từ phiên đăng nhập |
| Điểm, học phí, học kỳ, giảng viên | Chưa có | Có |
| Lược đồ CSDL | `schema.sql` trống | Migration Flyway có phiên bản |
