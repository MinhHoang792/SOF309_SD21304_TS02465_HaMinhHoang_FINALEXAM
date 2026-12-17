# TEST CASE DOCUMENTATION
# CLINIC SCHEDULE MINI – SOF309

## 1. Thông tin dự án

| Thuộc tính | Nội dung |
|---|---|
| Tên dự án | Clinic Schedule Mini |
| Môn học | SOF309 – Kiểm thử nâng cao cùng AI |
| Công nghệ | Java 17, Maven, Servlet, JSP |
| Unit Testing | JUnit 5 |
| Integration Testing | TestNG |
| End-to-End Testing | Selenium WebDriver |
| Mocking | Mockito |
| Test Report | Maven Surefire, TestNG, ExtentReports |

## 2. Mục tiêu kiểm thử

Tài liệu này mô tả các trường hợp kiểm thử cho hệ thống Clinic Schedule Mini, tập trung vào các chức năng:

- Đăng nhập và xác thực người dùng.
- Đăng ký tài khoản.
- Đăng xuất.
- Quản lý dịch vụ khám.
- Tìm kiếm dịch vụ.
- Tính toán hóa đơn và bảo hiểm.
- Kiểm tra quyền truy cập khi chưa đăng nhập.
- Kiểm thử luồng nghiệp vụ trên giao diện web.

Mục tiêu là phát hiện lỗi trong từng tầng Service, Servlet và giao diện người dùng, đồng thời xác nhận hệ thống hoạt động đúng theo yêu cầu nghiệp vụ.

## 3. Phương pháp thiết kế kiểm thử

Quá trình thiết kế Test Case sử dụng GenAI kết hợp RAG (Retrieval-Augmented Generation).

### 3.1. Nguồn dữ liệu RAG

Tài liệu nghiệp vụ được sử dụng làm nguồn tham chiếu:

`BUSINESS_RULES.md`

Quy trình:

1. Đọc và phân tích nội dung BUSINESS_RULES.md.
2. Trích xuất các quy tắc nghiệp vụ liên quan đến đăng nhập, đăng ký, quản lý dịch vụ và thanh toán.
3. Sử dụng GenAI để đề xuất các trường hợp kiểm thử.
4. Đối chiếu Test Case được đề xuất với yêu cầu nghiệp vụ.
5. Chuyển các Test Case phù hợp thành mã kiểm thử JUnit, TestNG và Selenium.
6. Thực thi kiểm thử và cập nhật kết quả Pass/Fail.

### 3.2. Các kỹ thuật kiểm thử

| Kỹ thuật | Mục đích | Ví dụ |
|---|---|---|
| Equivalence Partitioning | Chia dữ liệu thành các nhóm hợp lệ và không hợp lệ | Tài khoản hợp lệ, tài khoản không tồn tại |
| Boundary Value Analysis | Kiểm tra các giá trị tại biên | Số lượng 1, 50 và các giá trị ngoài giới hạn |
| Negative Testing | Kiểm tra dữ liệu sai hoặc hành động không hợp lệ | Đăng nhập sai mật khẩu, phí dịch vụ bằng 0 |
| Positive Testing | Kiểm tra các luồng nghiệp vụ hợp lệ | Đăng nhập thành công, tạo dịch vụ thành công |
| Integration Testing | Kiểm tra sự phối hợp giữa Servlet và Service | Servlet gọi AuthService |
| End-to-End Testing | Kiểm tra luồng từ giao diện đến xử lý nghiệp vụ | Đăng ký, đăng nhập và quản lý dịch vụ |

## 4. Tổng quan số lượng Test Case

| Loại kiểm thử | Lớp kiểm thử | Số Test Case |
|---|---:|---:|
| JUnit 5 – Service Layer | 3 | 22 |
| TestNG – Servlet Layer | 5 | 16 |
| Selenium – End-to-End | 1 | 8 |
| **Tổng cộng** | **9** | **46** |

Yêu cầu tối thiểu: 28 Test Case.

Số lượng hiện tại: 46 Test Case.

Kết quả: Đạt yêu cầu số lượng kiểm thử.

---

# 5. JUNIT 5 – SERVICE LAYER TESTING

**Tổng số:** 22 Test Case  
**Số lớp:** 3  
**Framework:** JUnit 5 + Mockito

## 5.1. AuthServiceTest

| ID | Test Case | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_JU_AUTH_01 | Đăng nhập thành công | admin / Admin123 | Trả về User hợp lệ | PASS |
| TC_JU_AUTH_02 | Đăng nhập sai mật khẩu | admin / Wrong123 | Trả về null | PASS |
| TC_JU_AUTH_03 | Đăng nhập tài khoản bị khóa | Tài khoản inactive | Ném IllegalStateException | PASS |
| TC_JU_AUTH_04 | Đăng nhập với username rỗng | Username trống | Trả về null, không truy vấn DataStore | PASS |
| TC_JU_AUTH_05 | Kiểm tra biên độ dài mật khẩu | 5, 6, 32, 33 ký tự | Chấp nhận 6–32 ký tự, từ chối ngoài giới hạn | PASS |
| TC_JU_AUTH_06 | Đăng ký tài khoản thành công | newuser / new@gmail.com / New123 | Lưu tài khoản thành công | PASS |
| TC_JU_AUTH_07 | Đăng ký username không hợp lệ | Username = ab | Ném IllegalArgumentException, không lưu | PASS |

**Lớp kiểm thử:** `com.demo.junit.AuthServiceTest`

## 5.2. BillingServiceTest

| ID | Test Case | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_JU_BILL_01 | Tính hóa đơn không giảm giá | 100.000 × 2 | 200.000 | PASS |
| TC_JU_BILL_02 | Tính giảm giá số lượng 10% | 100.000 × 3 | 270.000 | PASS |
| TC_JU_BILL_03 | Tính giảm giá số lượng 15% | 100.000 × 6 | 510.000 | PASS |
| TC_JU_BILL_04 | Kiểm tra phí dịch vụ không hợp lệ | Fee = 0 và -100 | Ném IllegalArgumentException | PASS |
| TC_JU_BILL_05 | Kiểm tra biên số lượng | Quantity = 0, 1, 50, 51 | Chấp nhận 1–50, từ chối ngoài giới hạn | PASS |
| TC_JU_BILL_06 | Tính hóa đơn với bảo hiểm VIPCARE | 200.000 | Tổng tiền 140.000 | PASS |
| TC_JU_BILL_07 | Mã bảo hiểm không hợp lệ | INVALID | Ném IllegalArgumentException | PASS |
| TC_JU_BILL_08 | Kiểm tra ngưỡng BHYT sau giảm giá | 6 dịch vụ, subtotal 1.100.000 | Sau giảm giá còn 935.000 | PASS |

**Lớp kiểm thử:** `com.demo.junit.BillingServiceTest`

## 5.3. ClinicServiceTest

| ID | Test Case | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_JU_CLINIC_01 | Lấy danh sách dịch vụ | Danh sách gồm 2 dịch vụ | Trả về 2 dịch vụ | PASS |
| TC_JU_CLINIC_02 | Tìm kiếm với từ khóa rỗng | Keyword = khoảng trắng | Trả về toàn bộ danh sách | PASS |
| TC_JU_CLINIC_03 | Tìm kiếm theo tên dịch vụ | Keyword = xet nghiem | Tìm thấy Xet nghiem mau | PASS |
| TC_JU_CLINIC_04 | Tạo dịch vụ hợp lệ | Mã, tên, khoa, phí 100.000, quota 10 | Chuẩn hóa dữ liệu và lưu thành công | PASS |
| TC_JU_CLINIC_05 | Tạo dịch vụ với phí không hợp lệ | Fee = 0 | Ném IllegalArgumentException, không lưu | PASS |
| TC_JU_CLINIC_06 | Cập nhật dịch vụ không tồn tại | ID = 999 | Ném ngoại lệ | PASS |
| TC_JU_CLINIC_07 | Xóa dịch vụ không tồn tại | ID = 999 | Ném ngoại lệ | PASS |

**Lớp kiểm thử:** `com.demo.junit.ClinicServiceTest`

### 5.4. Kết quả JUnit 5

| Lớp kiểm thử | Tổng số | Pass | Fail |
|---|---:|---:|---:|
| AuthServiceTest | 7 | 7 | 0 |
| BillingServiceTest | 8 | 8 | 0 |
| ClinicServiceTest | 7 | 7 | 0 |
| **Tổng cộng** | **22** | **22** | **0** |

Lệnh thực thi:

```bash
mvn clean test -Pjunit
```

Kết quả Maven:

```text
Tests run: 22, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

---

# 6. TESTNG – SERVLET LAYER TESTING

**Tổng số:** 16 Test Case  
**Số lớp:** 5  
**Framework:** TestNG  
**Groups:** smoke, regression

## 6.1. LoginServletTest

| ID | Test Case | Group | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_TNG_LOGIN_01 | Kiểm tra truy cập trang đăng nhập | Smoke | Chuyển tiếp đến trang login | PASS |
| TC_TNG_LOGIN_02 | Đăng nhập thành công | Smoke | Xác thực và chuyển đến trang dịch vụ | PASS |
| TC_TNG_LOGIN_03 | Đăng nhập với thông tin không hợp lệ | Regression | Hiển thị thông báo lỗi | PASS |

**Lớp kiểm thử:** `com.demo.testng.LoginServletTest`

## 6.2. LogoutServletTest

| ID | Test Case | Group | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_TNG_LOGOUT_01 | Đăng xuất người dùng | Smoke | Hủy session và chuyển về login | PASS |

**Lớp kiểm thử:** `com.demo.testng.LogoutServletTest`

## 6.3. RegisterServletTest

| ID | Test Case | Group | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_TNG_REGISTER_01 | Đăng ký tài khoản hợp lệ | Regression | Gọi AuthService và chuyển về login | PASS |
| TC_TNG_REGISTER_02 | Đăng ký dữ liệu không hợp lệ | Regression | Hiển thị lỗi, không chuyển hướng thành công | PASS |

**Lớp kiểm thử:** `com.demo.testng.RegisterServletTest`

## 6.4. ServiceServletTest

| ID | Test Case | Group | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_TNG_SERVICE_01 | Truy cập dịch vụ khi chưa đăng nhập | Smoke | Chuyển hướng về login | PASS |
| TC_TNG_SERVICE_02 | Gửi yêu cầu POST khi chưa đăng nhập | Regression | Chuyển hướng về login, không thực hiện tạo dữ liệu | PASS |

**Lớp kiểm thử:** `com.demo.testng.ServiceServletTest`

## 6.5. ServletTests

| ID | Test Case | Group | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_TNG_SERVLET_01 | GET Login chuyển tiếp trang đăng nhập | Smoke | Forward đến login.jsp | PASS |
| TC_TNG_SERVLET_02 | Đăng nhập thành công | Smoke | Lưu currentUser và redirect /services | PASS |
| TC_TNG_SERVLET_03 | Đăng nhập sai thông tin | Regression | Gán thông báo lỗi và forward | PASS |
| TC_TNG_SERVLET_04 | Đăng ký thành công | Regression | Gọi AuthService và redirect login | PASS |
| TC_TNG_SERVLET_05 | Đăng ký dữ liệu không hợp lệ | Regression | Hiển thị lỗi và forward register.jsp | PASS |
| TC_TNG_SERVLET_06 | Đăng xuất và hủy session | Smoke | Invalidate session và redirect login | PASS |
| TC_TNG_SERVLET_07 | GET dịch vụ khi chưa đăng nhập | Smoke | Redirect login | PASS |
| TC_TNG_SERVLET_08 | POST dịch vụ khi chưa đăng nhập | Regression | Redirect login, không gọi thao tác tạo | PASS |

**Lớp kiểm thử:** `com.demo.testng.ServletTests`

### 6.6. Phân nhóm TestNG

| Group | Số Test Case |
|---|---:|
| Smoke | 8 |
| Regression | 8 |
| **Tổng cộng** | **16** |

### 6.7. Kết quả TestNG

Lệnh chạy toàn bộ TestNG:

```bash
mvn clean test -Ptestng
```

Kết quả:

```text
Tests run: 16, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

Lệnh chạy nhóm Smoke:

```bash
mvn clean test -Ptestng -Dgroups=smoke
```

Kết quả:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

---

# 7. SELENIUM – END-TO-END TESTING

**Tổng số:** 8 Test Case  
**Số lớp:** 1  
**Framework:** Selenium WebDriver + JUnit 5

## 7.1. ClinicE2ETest

| ID | Test Case | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC_SE_01 | Đăng ký username không hợp lệ | Username = x, email không hợp lệ | Hiển thị thông báo lỗi | PASS |
| TC_SE_02 | Đăng ký thành công | Username và email duy nhất, password Clinic123 | URL có registered=true | PASS |
| TC_SE_03 | Đăng nhập sai mật khẩu | Mật khẩu không chính xác | Hiển thị thông báo lỗi | PASS |
| TC_SE_04 | Đăng nhập thành công | Tài khoản hợp lệ | Chuyển đến trang /services | PASS |
| TC_SE_05 | Tạo dịch vụ khám | Mã dịch vụ mới, phí 150.000, quota 20 | Dịch vụ hiển thị trong danh sách | PASS |
| TC_SE_06 | Cập nhật dịch vụ | Phí 200.000, quota 30 | Thông tin mới được hiển thị | PASS |
| TC_SE_07 | Tìm kiếm dịch vụ | Mã dịch vụ vừa cập nhật | Hiển thị dịch vụ phù hợp | PASS |
| TC_SE_08 | Xóa dịch vụ | Mã dịch vụ vừa cập nhật | Dịch vụ không còn trong danh sách | PASS |

**Lớp kiểm thử:** `com.demo.selenium.tests.ClinicE2ETest`

### 7.2. Kết quả Selenium

Lệnh thực thi:

```bash
mvn clean test -Pselenium
```

Kết quả Maven:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

Selenium thực hiện kiểm thử trên trình duyệt Chrome và sử dụng Embedded Tomcat để khởi động ứng dụng phục vụ kiểm thử.

---

# 8. TỔNG HỢP KẾT QUẢ KIỂM THỬ

## 8.1. Thống kê tổng thể

| Loại kiểm thử | Tổng Test Case | Pass | Fail |
|---|---:|---:|---:|
| JUnit 5 | 22 | 22 | 0 |
| TestNG | 16 | 16 | 0 |
| Selenium | 8 | 8 | 0 |
| **Tổng cộng** | **46** | **46** | **0** |

**Tỷ lệ Pass:** 100%

**Tỷ lệ Fail:** 0%

## 8.2. Đánh giá

Qua quá trình thực thi:

- JUnit 5 xác nhận các nghiệp vụ Service hoạt động đúng theo dữ liệu kiểm thử.
- TestNG xác nhận các Servlet xử lý đúng yêu cầu đăng nhập, đăng ký, đăng xuất và kiểm tra quyền truy cập.
- Selenium xác nhận các luồng nghiệp vụ chính hoạt động trên giao diện web.
- Các nhóm kiểm thử Smoke và Regression đều thực thi thành công theo kết quả Maven đã ghi nhận.

## 8.3. Các lệnh thực thi

```bash
# Chạy JUnit 5
mvn clean test -Pjunit

# Chạy toàn bộ TestNG
mvn clean test -Ptestng

# Chạy TestNG Smoke
mvn clean test -Ptestng -Dgroups=smoke

# Chạy Selenium
mvn clean test -Pselenium
```

---

# 9. KẾT LUẬN

Dự án Clinic Schedule Mini đã xây dựng được bộ kiểm thử gồm 46 Test Case, phân chia thành ba tầng:

1. **JUnit 5:** 22 Test Case kiểm thử Service Layer.
2. **TestNG:** 16 Test Case kiểm thử Servlet Layer.
3. **Selenium:** 8 Test Case kiểm thử End-to-End.

Bộ kiểm thử áp dụng các kỹ thuật Equivalence Partitioning, Boundary Value Analysis, Positive Testing và Negative Testing.

GenAI kết hợp RAG từ tài liệu BUSINESS_RULES.md được sử dụng để hỗ trợ phân tích yêu cầu và thiết kế Test Case.

Kết quả thực thi theo các log Maven đã cung cấp: cả ba nhóm kiểm thử đều BUILD SUCCESS, không có test thất bại.

**Tổng số: 46 Test Case – 46 Pass – 0 Fail.**