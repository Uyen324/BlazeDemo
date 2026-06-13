# Hướng dẫn sử dụng BlazeDemo Booking Test Framework

Dự án này là một Automation Test Framework chuyên nghiệp được xây dựng theo mô hình **Page Object Model (POM)** kết hợp **Java, Cucumber (Gherkin), TestNG, Selenium** và **Maven** nhằm kiểm thử chức năng đặt vé của ứng dụng [BlazeDemo](http://blazedemo.com) (không bao gồm đăng nhập/đăng ký).

---

## 📂 Cấu trúc thư mục dự án

```text
BlazeDemo/
├── .vscode/
│   └── settings.json           # Cấu hình tự động ánh xạ glue path cho Cucumber extension
├── src/
│   └── test/
│       ├── java/
│       │   └── com/example/
│       │       ├── driver/
│       │       │   └── DriverManager.java   # Quản lý ThreadLocal WebDriver (hỗ trợ chạy song song)
│       │       ├── pages/
│       │       │   ├── BasePage.java        # Chứa các phương thức Selenium wrapper dùng chung
│       │       │   ├── HomePage.java        # Page Object: Trang chủ tìm kiếm chuyến bay
│       │       │   ├── ReservePage.java     # Page Object: Trang chọn chuyến bay
│       │       │   ├── PurchasePage.java    # Page Object: Trang điền thông tin hành khách
│       │       │   └── ConfirmationPage.java# Page Object: Trang xác nhận giao dịch thành công
│       │       ├── runner/
│       │       │   └── TestRunner.java      # Runner của Cucumber sử dụng TestNG để chạy test
│       │       └── steps/
│       │           ├── Hooks.java           # Cucumber Hooks (SetUp, TearDown, chụp ảnh lỗi)
│       │           └── BookingSteps.java    # Step definitions cho kịch bản đặt vé & edge cases
│       └── resources/
│           ├── features/
│           │   └── booking.feature          # Feature file chứa Happy và Invalid scenarios
│           └── testng.xml                   # Cấu hình TestNG suite để khởi chạy runner
├── pom.xml                                  # Cấu hình dependencies và build plugins của Maven
└── README.md                                # Tài liệu hướng dẫn sử dụng (file này)
```

---

## 🛠️ Cài đặt Plugin & Cấu hình môi trường (VS Code)

Để chạy được các file `.feature` trực tiếp và tự động liên kết các Step (không bị lỗi **"No references found"** hoặc **"Undefined step"**), vui lòng thực hiện:

### Bước 1: Cài đặt Extension trong VS Code
Cài đặt các extension sau trong VS Code:
1. **Cucumber** (nhà phát triển *Cucumber* - extension chính thức).
2. **Cucumber (Gherkin) Full Support** (nhà phát triển *Alexandre Suba* - khuyên dùng để liên kết nhanh từ file feature sang code Java bằng phím `F12` hoặc giữ `Ctrl` + click).

### Bước 2: Cấu hình Glue Path (Đã tự động cấu hình)
* Bạn **không cần phải tự nhập glue path**. Tôi đã tạo sẵn file cấu hình [settings.json](file:///d:/Tester/BlazeDemo/.vscode/settings.json) trong thư mục `.vscode/`.
* File này tự động khai báo glue path và features path để extension tự nhận diện liên kết code:
  * `cucumber.features`: `src/test/resources/features/**/*.feature`
  * `cucumber.glue`: `src/test/java/com/example/steps/**/*.java`
  * `cucumberautocomplete.steps`: `src/test/java/com/example/steps/*.java`

---

## 🚀 Hướng dẫn chạy Test

### Cách 1: Chạy trực tiếp từ file Feature trong VS Code
Khi mở file [booking.feature](file:///d:/Tester/BlazeDemo/src/test/resources/features/booking.feature), bạn sẽ thấy nút **Run** (hoặc **Debug**) nhỏ xuất hiện ngay phía trên mỗi `Scenario`.
Click vào nút đó để chạy trực tiếp scenario đó.

### Cách 2: Chạy thông qua file Runner của TestNG (Khuyên dùng)
1. Mở file [TestRunner.java](file:///d:/Tester/BlazeDemo/src/test/java/com/example/runner/TestRunner.java).
2. Click chuột phải chọn **Run Test** hoặc click vào biểu tượng chạy của TestNG ngay trên tên lớp `TestRunner` để chạy toàn bộ file feature.

### Cách 3: Chạy bằng dòng lệnh Maven (CLI)
Mở Terminal trong thư mục dự án và chạy:

```bash
# Chạy toàn bộ các test case
mvn clean test

# Chạy test trên trình duyệt ẩn danh (Headless mode)
mvn clean test -Dheadless=true

# Chạy test với trình duyệt cụ thể (Ví dụ: Firefox thay vì Chrome)
mvn clean test -Dbrowser=firefox
```

---

## 📊 Kết quả báo cáo (Cucumber Reports)

Báo cáo kết quả kiểm thử dạng HTML trực quan sẽ được tạo ra tại:
📂 `target/cucumber-reports/cucumber.html`

Bạn chỉ cần mở file này bằng bất kỳ trình duyệt web nào để xem giao diện báo cáo chi tiết. Nếu có Scenario bị lỗi, hệ thống sẽ tự động chụp màn hình và đính kèm trực tiếp vào báo cáo.
