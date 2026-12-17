# AI_EVIDENCE.md — Test Plan (Y2) & Minh chứng 5 Giai đoạn AI (Y6)

# PHẦN 1: TEST PLAN NGẮN GỌN (Y2)

## 1. Mục tiêu kiểm thử

Kiểm tra tính đúng đắn của các chức năng chính trong hệ thống Clinic Schedule Mini, đảm bảo các nghiệp vụ hoạt động theo tài liệu BUSINESS_RULES.md.

Các mục tiêu cụ thể:

- Kiểm tra chức năng đăng nhập, đăng ký và đăng xuất.
- Kiểm tra nghiệp vụ quản lý dịch vụ khám.
- Kiểm tra tính toán hóa đơn và áp dụng bảo hiểm.
- Kiểm tra quyền truy cập đối với người dùng chưa đăng nhập.
- Kiểm tra các luồng nghiệp vụ từ giao diện người dùng bằng Selenium.
- Phát hiện và ghi nhận các lỗi không tuân thủ BUSINESS_RULES.md.

## 2. Phạm vi kiểm thử

| Tầng kiểm thử | Thành phần | Công cụ |
|---|---|---|
| Unit Testing | AuthService | JUnit 5, Mockito |
| Unit Testing | ClinicService | JUnit 5, Mockito |
| Unit Testing | BillingService | JUnit 5, Mockito |
| Integration Testing | LoginServlet | TestNG, Mockito |
| Integration Testing | RegisterServlet | TestNG, Mockito |
| Integration Testing | LogoutServlet | TestNG, Mockito |
| Integration Testing | ServiceServlet | TestNG, Mockito |
| End-to-End Testing | Đăng nhập, đăng ký, quản lý dịch vụ | Selenium WebDriver, Page Object Model |

## 3. Môi trường kiểm thử

| Thành phần | Phiên bản / Công cụ |
|---|---|
| Ngôn ngữ lập trình | Java 17 |
| Build Tool | Maven |
| Web Server | Embedded Tomcat 10.1 |
| Unit Test | JUnit 5 |
| Integration Test | TestNG |
| Mocking | Mockito |
| UI Automation | Selenium WebDriver 4.27.0 |
| Browser | Google Chrome |
| Test Report | Maven Surefire, TestNG, ExtentReports |
| CI/CD | GitHub Actions |

## 4. Phương pháp kiểm thử

- Equivalence Partitioning: phân chia dữ liệu thành nhóm hợp lệ và không hợp lệ.
- Boundary Value Analysis: kiểm tra các giá trị tại giới hạn đầu vào.
- Positive Testing: kiểm tra các luồng nghiệp vụ hợp lệ.
- Negative Testing: kiểm tra dữ liệu không hợp lệ và các tình huống bị từ chối.
- Integration Testing: kiểm tra sự phối hợp giữa Servlet và Service.
- End-to-End Testing: kiểm tra luồng hoạt động từ giao diện đến xử lý nghiệp vụ.

## 5. Tiêu chí hoàn thành

- Có tối thiểu 28 Test Case.
- Các lớp kiểm thử JUnit 5, TestNG và Selenium được xây dựng.
- Có nhóm TestNG Smoke để kiểm tra nhanh các chức năng quan trọng.
- Các trường hợp kiểm thử được đối chiếu với BUSINESS_RULES.md.
- Kết quả Pass/Fail được cập nhật theo log thực thi.
- Workflow GitHub Actions được cấu hình để tự động chạy kiểm thử.

## 6. Thống kê Test Case

| Loại kiểm thử | Số lớp | Số Test Case |
|---|---:|---:|
| JUnit 5 | 3 | 22 |
| TestNG | 5 | 16 |
| Selenium | 1 | 8 |
| **Tổng cộng** | **9** | **46** |

Số lượng Test Case hiện tại vượt yêu cầu tối thiểu 28 Test Case.

---

# PHẦN 2: MINH CHỨNG 5 GIAI ĐOẠN SỬ DỤNG AI (Y6)

## Giai đoạn 1: Phân tích BUSINESS_RULES.md và thiết kế Test Case

### Mục tiêu

Sử dụng GenAI kết hợp RAG để phân tích yêu cầu nghiệp vụ trong BUSINESS_RULES.md và đề xuất các trường hợp kiểm thử phù hợp.

### Prompt đã sử dụng

```text
Bạn là chuyên gia kiểm thử phần mềm.

Hãy phân tích tài liệu BUSINESS_RULES.md của dự án
Clinic Schedule Mini.

Dựa trên các quy tắc nghiệp vụ, hãy:
1. Xác định các chức năng cần kiểm thử.
2. Thiết kế Test Case cho đăng nhập và đăng ký.
3. Thiết kế Test Case cho quản lý dịch vụ khám.
4. Thiết kế Test Case cho tính toán hóa đơn và bảo hiểm.
5. Áp dụng Equivalence Partitioning.
6. Áp dụng Boundary Value Analysis.
7. Bổ sung Negative Testing.
8. Phân chia Test Case cho JUnit 5, TestNG và Selenium.

Mỗi Test Case cần có:
- Test Case ID.
- Tên kiểm thử.
- Dữ liệu đầu vào.
- Các bước thực hiện.
- Kết quả mong đợi.
```

### Kết quả AI

AI hỗ trợ:

- Phân tích các quy tắc nghiệp vụ.
- Xác định những trường hợp kiểm thử hợp lệ và không hợp lệ.
- Đề xuất các trường hợp kiểm thử biên.
- Phân chia Test Case theo từng tầng kiểm thử.
- Tạo cấu trúc bảng Test Case.

### Hiệu chỉnh của sinh viên

- Đối chiếu từng Test Case với BUSINESS_RULES.md.
- Loại bỏ các trường hợp không phù hợp với chức năng thực tế.
- Điều chỉnh dữ liệu đầu vào theo cấu trúc chương trình.
- Bổ sung các trường hợp kiểm tra quyền truy cập và dữ liệu không hợp lệ.

### Kết quả cuối cùng

Hoàn thiện tài liệu testcase.md với 46 Test Case thuộc 3 nhóm JUnit 5, TestNG và Selenium.

---

## Giai đoạn 2: Sinh code JUnit 5 (Service & Boundary Testing)

### Mục tiêu

Sử dụng AI hỗ trợ tạo mã kiểm thử cho các lớp Service, tập trung vào nghiệp vụ và kiểm tra dữ liệu biên.

### Prompt đã sử dụng

```text
Bạn là chuyên gia Java Unit Testing.

Hãy hỗ trợ viết JUnit 5 Test cho các lớp:
- AuthService
- ClinicService
- BillingService

Yêu cầu:
1. Sử dụng JUnit 5.
2. Sử dụng Mockito để mock các dependency khi cần.
3. Kiểm tra trường hợp thành công.
4. Kiểm tra dữ liệu không hợp lệ.
5. Kiểm tra Boundary Value Analysis.
6. Kiểm tra các trường hợp ngoại lệ.
7. Sử dụng assertEquals, assertNull,
   assertThrows và verify phù hợp.

Mã kiểm thử phải phù hợp với cấu trúc
và phương thức thực tế của dự án.
```

### Kết quả AI

AI hỗ trợ xây dựng các lớp:

- AuthServiceTest.java
- BillingServiceTest.java
- ClinicServiceTest.java

Các nội dung được kiểm thử:

- Đăng nhập thành công và thất bại.
- Kiểm tra tài khoản bị khóa.
- Kiểm tra username và password không hợp lệ.
- Kiểm tra giới hạn số lượng dịch vụ.
- Kiểm tra phí dịch vụ.
- Kiểm tra giảm giá và bảo hiểm.
- Kiểm tra tạo, tìm kiếm, cập nhật và xóa dịch vụ.

### Hiệu chỉnh của sinh viên

- Kiểm tra lại phương thức thực tế trong các lớp Service.
- Điều chỉnh dữ liệu mock cho phù hợp.
- Kiểm tra lại giá trị mong đợi trong phép tính hóa đơn.
- Điều chỉnh các assertion để phản ánh đúng quy tắc nghiệp vụ.

### Kết quả thực thi

Lệnh:

```bash
mvn clean test -Pjunit
```

Kết quả:

```text
Tests run: 22, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

---

## Giai đoạn 3: Sinh code TestNG + Mockito (Servlet & Smoke Testing)

### Mục tiêu

Sử dụng AI hỗ trợ xây dựng kiểm thử cho Servlet, tập trung vào xử lý request, response, session và điều hướng trang.

### Prompt đã sử dụng

```text
Bạn là chuyên gia kiểm thử Java Servlet bằng TestNG.

Hãy tạo các lớp kiểm thử cho:
- LoginServlet
- RegisterServlet
- LogoutServlet
- ServiceServlet

Yêu cầu:
1. Sử dụng TestNG.
2. Sử dụng Mockito để mock HttpServletRequest.
3. Mock HttpServletResponse.
4. Mock HttpSession.
5. Kiểm tra forward và redirect.
6. Kiểm tra trường hợp đăng nhập thành công.
7. Kiểm tra đăng nhập thất bại.
8. Kiểm tra đăng xuất.
9. Kiểm tra quyền truy cập khi chưa đăng nhập.
10. Phân nhóm test bằng smoke và regression.

Đảm bảo code tương thích với các phương thức
và constructor thực tế trong dự án.
```

### Kết quả AI

AI hỗ trợ tạo các lớp:

- LoginServletTest.java
- LogoutServletTest.java
- RegisterServletTest.java
- ServiceServletTest.java
- ServletTests.java

Các nội dung kiểm thử:

- Kiểm tra trang đăng nhập.
- Kiểm tra xác thực người dùng.
- Kiểm tra đăng ký tài khoản.
- Kiểm tra đăng xuất và hủy session.
- Kiểm tra truy cập trang dịch vụ khi chưa đăng nhập.
- Kiểm tra các thao tác POST không được phép.

### Phân nhóm TestNG

| Group | Số Test Case |
|---|---:|
| Smoke | 8 |
| Regression | 8 |
| **Tổng cộng** | **16** |

### Hiệu chỉnh của sinh viên

- Kiểm tra lại các phương thức doGet và doPost.
- Điều chỉnh mock request, response và session.
- Kiểm tra URL redirect và đường dẫn JSP.
- Kiểm tra group Smoke và Regression.
- Đối chiếu assertion với hành vi thực tế của Servlet.

### Kết quả thực thi

Chạy toàn bộ TestNG:

```bash
mvn clean test -Ptestng
```

Kết quả:

```text
Tests run: 16, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

Chạy nhóm Smoke:

```bash
mvn clean test -Ptestng -Dgroups=smoke
```

Kết quả:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

---

## Giai đoạn 4: Sinh code Selenium POM + Screenshot/ExtentReport

### Mục tiêu

Sử dụng AI hỗ trợ xây dựng kiểm thử tự động giao diện web theo mô hình Page Object Model (POM).

### Prompt đã sử dụng

```text
Bạn là chuyên gia Selenium WebDriver và Page Object Model.

Hãy hỗ trợ xây dựng Selenium E2E Test
cho dự án Clinic Schedule Mini.

Các chức năng cần kiểm thử:
1. Đăng ký tài khoản.
2. Kiểm tra đăng ký không hợp lệ.
3. Đăng nhập thành công.
4. Đăng nhập sai mật khẩu.
5. Tạo dịch vụ khám.
6. Cập nhật dịch vụ.
7. Tìm kiếm dịch vụ.
8. Xóa dịch vụ.

Yêu cầu:
- Sử dụng Selenium WebDriver.
- Sử dụng JUnit 5.
- Áp dụng Page Object Model.
- Tách các thao tác giao diện thành Page Class.
- Sử dụng WebDriverWait khi cần.
- Khởi động ứng dụng bằng Embedded Tomcat.
- Đảm bảo WebDriver được đóng sau khi kiểm thử.
- Có thể tích hợp screenshot và ExtentReports
  để hỗ trợ báo cáo kết quả.
```

### Kết quả AI

AI hỗ trợ xây dựng:

- ClinicE2ETest.java
- LoginPage.java
- RegisterPage.java
- ServicePage.java
- Các thao tác tương tác với trình duyệt Chrome.
- Cấu trúc kiểm thử theo Page Object Model.

Các luồng E2E được kiểm thử:

- Đăng ký không hợp lệ.
- Đăng ký thành công.
- Đăng nhập sai mật khẩu.
- Đăng nhập thành công.
- Tạo dịch vụ.
- Cập nhật dịch vụ.
- Tìm kiếm dịch vụ.
- Xóa dịch vụ.

### Hiệu chỉnh của sinh viên

- Kiểm tra lại locator của các phần tử HTML.
- Điều chỉnh đường dẫn URL theo ứng dụng.
- Kiểm tra thứ tự thực thi các Test Case.
- Điều chỉnh dữ liệu đăng ký để tránh trùng tài khoản.
- Kiểm tra quá trình khởi động và đóng Embedded Tomcat.
- Kiểm tra quá trình mở và đóng Chrome WebDriver.

### Kết quả thực thi

Lệnh:

```bash
mvn clean test -Pselenium
```

Kết quả:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

---

## Giai đoạn 5: Đối soát Bug thực tế và hoàn thiện CI/CD

### Mục tiêu

Sử dụng AI hỗ trợ phân tích lỗi, đối chiếu kết quả kiểm thử với BUSINESS_RULES.md và hoàn thiện quy trình tự động hóa kiểm thử.

### Prompt đã sử dụng

```text
Bạn là chuyên gia kiểm thử phần mềm và CI/CD.

Dựa trên:
- BUSINESS_RULES.md
- Source code Java
- Kết quả Maven Test
- Báo cáo JUnit, TestNG và Selenium

Hãy hỗ trợ:
1. Phân tích lỗi trong quá trình kiểm thử.
2. Đối chiếu hành vi thực tế với yêu cầu nghiệp vụ.
3. Xác định nguyên nhân của lỗi nếu có.
4. Đề xuất hướng sửa lỗi phù hợp.
5. Kiểm tra cấu hình Maven Surefire.
6. Xây dựng GitHub Actions workflow.
7. Tự động chạy nhóm TestNG Smoke.
8. Lưu trữ báo cáo kiểm thử sau khi chạy CI.
```

### Kết quả AI

AI hỗ trợ:

- Phân tích kết quả Maven.
- Phân biệt lỗi kiểm thử với cảnh báo môi trường.
- Kiểm tra cấu hình Maven Surefire và TestNG.
- Đề xuất cấu hình GitHub Actions.
- Đề xuất lưu trữ báo cáo kiểm thử.
- Đối chiếu kết quả thực thi với các yêu cầu trong BUSINESS_RULES.md.

### Hiệu chỉnh của sinh viên

- Kiểm tra lại các lỗi được AI phân tích.
- Chạy lại các lệnh Maven để xác nhận kết quả.
- Điều chỉnh cấu hình Maven profile.
- Kiểm tra cấu hình group Smoke.
- Kiểm tra quá trình khởi động Embedded Tomcat trong Selenium.
- Đối chiếu kết quả thực tế với báo cáo kiểm thử.

### Các vấn đề kỹ thuật đã ghi nhận

1. **Cảnh báo Selenium CDP:** Phiên bản Chrome mới hơn phiên bản CDP được Selenium 4.27.0 hỗ trợ trực tiếp. Đây là cảnh báo tương thích, không phải lỗi kiểm thử trong lần chạy có kết quả thành công.
2. **Cảnh báo SLF4J:** Không tìm thấy StaticLoggerBinder tương ứng nên logging có thể sử dụng chế độ NOP. Cảnh báo này không làm các Test Case thất bại.
3. **Cảnh báo Tomcat:** Một số cảnh báo liên quan đến quá trình đóng Embedded Tomcat và quyền truy cập module Java. Cần phân biệt với lỗi nghiệp vụ.

**Lưu ý:** Các nội dung trên là vấn đề kỹ thuật/cảnh báo môi trường, không được tính là bug nghiệp vụ đã xác nhận.

### Bug nghiệp vụ

Tại thời điểm lập tài liệu, các log Maven đã cung cấp cho thấy:

- JUnit 5: 22 Test Case Pass.
- TestNG: 16 Test Case Pass.
- Selenium: 8 Test Case Pass.

Chưa có log Fail hoặc bằng chứng tái hiện lỗi nghiệp vụ được cung cấp để xác nhận bug thực tế. Vì vậy, không ghi nhận bug nghiệp vụ chưa được kiểm chứng.

### Kết quả kiểm thử tổng hợp

| Nhóm kiểm thử | Tổng số | Pass | Fail |
|---|---:|---:|---:|
| JUnit 5 | 22 | 22 | 0 |
| TestNG | 16 | 16 | 0 |
| Selenium | 8 | 8 | 0 |
| **Tổng cộng** | **46** | **46** | **0** |

### CI/CD

Workflow được tổ chức tại:

`.github/workflows/test.yml`

Các nội dung cần có trong quy trình:

- Kích hoạt khi push hoặc pull request.
- Thiết lập Java 17.
- Chạy Maven TestNG Smoke.
- Cấu hình Chrome Headless cho Selenium nếu workflow chạy E2E.
- Lưu trữ báo cáo kiểm thử sau khi thực thi.

**Trạng thái:** Cần đối chiếu với kết quả chạy thực tế trên GitHub Actions trước khi xác nhận CI/CD đã chạy thành công.

---

# PHẦN 3: TỔNG KẾT

## 1. Kết quả đạt được

| Nội dung | Kết quả |
|---|---|
| Phân tích BUSINESS_RULES.md | Hoàn thành |
| Thiết kế Test Case | 46 Test Case |
| JUnit 5 | 22 Test Case |
| TestNG | 16 Test Case |
| TestNG Smoke | 8 Test Case |
| Selenium POM | 8 Test Case |
| Kết quả Maven | Các nhóm đã chạy đều BUILD SUCCESS |
| CI/CD | Có cấu hình workflow, cần xác nhận kết quả trên GitHub Actions |

## 2. Đánh giá vai trò của AI

AI đã hỗ trợ sinh viên trong các công việc:

- Phân tích yêu cầu nghiệp vụ.
- Đề xuất Test Case.
- Tạo mã kiểm thử JUnit 5.
- Tạo mã kiểm thử TestNG và Mockito.
- Xây dựng Selenium Page Object Model.
- Phân tích log và hỗ trợ cấu hình CI/CD.

Sinh viên chịu trách nhiệm kiểm tra, điều chỉnh mã nguồn, xác nhận kết quả thực thi và đảm bảo Test Case phù hợp với yêu cầu thực tế.

## 3. Kết luận

Thông qua 5 giai đoạn sử dụng AI, dự án Clinic Schedule Mini đã xây dựng được bộ kiểm thử gồm 46 Test Case, bao phủ Service Layer, Servlet Layer và giao diện End-to-End.

Các nhóm kiểm thử đã được thực thi thành công theo log Maven được ghi nhận. GenAI kết hợp RAG giúp hỗ trợ quá trình phân tích yêu cầu, thiết kế kiểm thử, tạo mã nguồn và hoàn thiện tài liệu minh chứng.