# Hệ Thống Quản Lý Người Dùng và Bán Hàng

## Tổng Quan

Hệ thống web application được xây dựng trên nền tảng Java Enterprise Edition, sử dụng công nghệ JSP/Servlet để phát triển một hệ thống quản lý người dùng tích hợp với chức năng thương mại điện tử. Hệ thống hỗ trợ hai vai trò chính: người dùng thông thường (US) và quản trị viên (AD), với các chức năng quản lý sản phẩm, đơn hàng, và giỏ hàng.

## Kiến Trúc Hệ Thống

### Mô Hình Kiến Trúc

Hệ thống được thiết kế theo mô hình kiến trúc ba tầng (Three-Tier Architecture):

- **Presentation Layer**: JSP pages và Servlet controllers
- **Business Logic Layer**: Controllers xử lý logic nghiệp vụ
- **Data Access Layer**: DAO (Data Access Object) pattern để tương tác với cơ sở dữ liệu

### Luồng Xử Lý Request

Hệ thống sử dụng mô hình Front Controller Pattern thông qua `MainController`, đóng vai trò là điểm vào duy nhất cho tất cả các request. Controller này phân tích tham số `action` từ request và điều hướng đến các controller chuyên biệt tương ứng.

```
Client Request → MainController → Specific Controller → DAO → Database
                                      ↓
                                   JSP View
```

## Cấu Trúc Dự Án

### Package Structure

```
sample/
├── controllers/     # Xử lý HTTP requests và điều phối logic
├── filter/          # Xử lý authentication và authorization
├── user/            # Domain model và data access cho User
├── product/         # Domain model và data access cho Product
├── order/           # Domain model và data access cho Order
├── orderdetail/     # Domain model và data access cho OrderDetail
└── utils/           # Utility classes và helper functions
```

### Design Patterns

#### Front Controller Pattern

`MainController` đóng vai trò là front controller duy nhất, tập trung xử lý routing logic dựa trên tham số `action` từ request.

#### Data Access Object (DAO) Pattern

Mỗi entity (User, Product, Order, OrderDetail) có một DAO class riêng biệt chịu trách nhiệm encapsulate tất cả các thao tác database và cung cấp interface đơn giản cho business layer.

#### Data Transfer Object (DTO) Pattern

Các DTO classes (`UserDTO`, `ProductDTO`, `OrderDTO`, `OrderDetailDTO`) được sử dụng để truyền dữ liệu giữa các tầng.

#### Filter Pattern

`AuthenFilter` được triển khai để xử lý authentication và authorization ở tầng filter, áp dụng cho tất cả requests thông qua annotation `@WebFilter`.

## Các Thành Phần Chính

### MainController

Servlet trung tâm xử lý tất cả các request với các đặc điểm:

- Sử dụng constants để định nghĩa các action và controller tương ứng
- Tích hợp Log4j2 để ghi log các request
- Xử lý cả GET và POST requests thông qua method `processRequest()`
- Forward request đến controller tương ứng hoặc JSP view

### Authentication và Authorization

#### AuthenFilter

Filter được áp dụng cho tất cả requests (`urlPatterns = {"/*"}`) và thực hiện:

1. **Resource Classification:**
   - `USER_RESOURCE`: Tài nguyên chỉ dành cho user thông thường
   - `ADMIN_RESOURCE`: Tài nguyên chỉ dành cho admin
   - `NON_AUTHEN_RESOURCE`: Tài nguyên không cần authentication

2. **Authentication Check:**
   - Kiểm tra session và attribute `LOGIN_USER`
   - Redirect về login page nếu chưa authenticated

3. **Authorization Check:**
   - Kiểm tra role của user (US hoặc AD)
   - Cho phép truy cập resource nếu role phù hợp
   - Redirect về login nếu không có quyền

#### LoginController

Controller xử lý quá trình đăng nhập với các tính năng:

1. **reCAPTCHA Verification:**
   - Tích hợp Google reCAPTCHA thông qua `VerifyUtils`
   - Xác thực captcha trước khi xử lý login

2. **User Authentication:**
   - Gọi `UserDAO.checkLogin()` để xác thực
   - Lưu thông tin user vào session

3. **Role-based Routing:**
   - Admin (AD) → `ViewAdminPageController`
   - User (US) → `user.jsp`
   - Hỗ trợ checkout flow với parameter `CHECKING_OUT`

4. **Logging:**
   - Ghi log các sự kiện đăng nhập thành công/thất bại

### Data Access Layer

#### DBUtils

Class cung cấp hai phương thức kết nối database:

1. **getConnection1()**: Direct JDBC connection sử dụng DriverManager
2. **getConnection()**: JNDI DataSource connection với connection pooling được quản lý bởi container, cấu hình trong `context.xml`

#### UserDAO

Quản lý tất cả các thao tác liên quan đến User:

- `checkLogin()`: Xác thực đăng nhập
- `getListUser()`: Tìm kiếm user theo tên
- `updateUser()`: Cập nhật thông tin user
- `delete()`: Xóa user
- `checkDuplicate()`: Kiểm tra userID trùng lặp
- `insert()`: Tạo user mới
- `isUserExist()`: Kiểm tra user tồn tại (cho Google login)
- `createGoogleUser()`: Tạo user từ Google account

Sử dụng PreparedStatement để thực hiện các truy vấn và proper resource cleanup trong finally blocks.

#### ProductDAO

Quản lý các thao tác với Product:

- CRUD operations cơ bản
- `getCurrentQuantity()`: Lấy số lượng hiện tại
- `updateQuantityByID()`: Cập nhật số lượng (giảm)
- `restoreQuantityByID()`: Khôi phục số lượng (tăng)
- `deactiveProductByID()`: Vô hiệu hóa sản phẩm
- `searchProductByID()` và `searchProductByName()`: Tìm kiếm
- `pagingSearchProductByID()` và `pagingSearchProductByName()`: Tìm kiếm có phân trang
- `getProductListPaging()`: Lấy danh sách có phân trang
- `countTotalProducts()`: Đếm tổng số sản phẩm

#### OrderDAO

Quản lý các thao tác với Order:

- CRUD operations
- `getOrderListByUserID()`: Lấy danh sách đơn hàng theo user
- `getTotalOrder()` và `getTotalOrderToday()`: Thống kê số đơn hàng
- `getTotalRevenue()` và `getTotalRevenueToday()`: Thống kê doanh thu

Sử dụng LocalDate cho date handling.

#### OrderDetailDAO

Quản lý chi tiết đơn hàng:

- `add()`: Thêm order detail
- `getOrderDetailByOrderID()`: Lấy chi tiết theo orderID
- `remove()`: Xóa order detail

### Business Logic Layer

#### Cart Management

Class `Cart` quản lý giỏ hàng sử dụng `HashMap<String, ProductDTO>`:

- `add()`: Thêm sản phẩm vào giỏ hàng, tự động cộng dồn nếu đã tồn tại
- `edit()`: Cập nhật số lượng sản phẩm
- `remove()`: Xóa sản phẩm khỏi giỏ hàng

Giỏ hàng được lưu trữ trong session để duy trì giữa các requests.

#### Checkout Process

`CheckOutController` xử lý quá trình thanh toán:

1. Kiểm tra authentication
2. Lấy giỏ hàng từ session
3. Tạo orderID mới sử dụng `Utils.generateID()`
4. Tính tổng tiền
5. Tạo Order record
6. Tạo OrderDetail records cho từng sản phẩm
7. Cập nhật số lượng sản phẩm trong kho
8. Xóa giỏ hàng

### Utility Classes

#### Utils

Cung cấp các helper methods:

- `getNumberFromString()`: Trích xuất số từ chuỗi
- `getCharacterFromString()`: Trích xuất ký tự từ chuỗi
- `generateID()`: Tạo ID mới dựa trên ID cuối cùng với format số có leading zeros (001, 010, 100)
- `closeConnection()`: Đóng database resources

#### VerifyUtils

Xử lý Google reCAPTCHA verification:

1. Nhận gRecaptchaResponse từ client
2. Gửi POST request đến Google API
3. Parse JSON response
4. Return boolean success status

Sử dụng HttpURLConnection để giao tiếp với Google reCAPTCHA API.

## Database Design

### Schema

Dựa trên các SQL queries trong code, cấu trúc database bao gồm:

**tblUsers:**
- userID (PK, String)
- fullName (String)
- roleID (String) - 'US' hoặc 'AD'
- password (String)
- status (String, optional)

**tblProduct:**
- pID (PK, String)
- name (String)
- price (Double)
- quantity (Integer)

**tblOrder:**
- orderID (PK, String)
- userID (FK → tblUsers.userID)
- date (Date)
- total (Double/Integer)

**tblOrderDetail:**
- orderID (FK → tblOrder.orderID)
- pID (FK → tblProduct.pID)
- price (Double)
- quantity (Integer)
- Composite PK: (orderID, pID)

### Database Connection

Hệ thống sử dụng Microsoft SQL Server với:

- Database name: UserManagement
- Connection pooling qua JNDI DataSource
- Configuration trong `context.xml`

## Security Implementation

### Các Tính Năng Bảo Mật

1. **SQL Injection Prevention:**
   - Sử dụng PreparedStatement cho tất cả queries
   - Parameterized queries

2. **Authentication Filter:**
   - Tập trung kiểm tra authentication
   - Session-based authentication

3. **reCAPTCHA Integration:**
   - Tích hợp Google reCAPTCHA để bảo vệ chống bot và brute force attacks

4. **Role-based Access Control:**
   - Phân quyền rõ ràng giữa User và Admin
   - Filter kiểm tra role trước khi cho phép truy cập resource

### Cấu Hình Bảo Mật

- Session timeout: 30 phút (cấu hình trong `web.xml`)
- Password storage: Plain text trong database
- reCAPTCHA secret key: Cấu hình trong `VerifyUtils`

## Logging và Monitoring

### Log4j2 Configuration

Hệ thống sử dụng Log4j2 với cấu hình:

**Appenders:**
- Console: Output ra console
- AllFile: Tất cả logs
- InfoFile: Chỉ INFO level và trên
- ErrorFile: Chỉ ERROR level

**Pattern:**
- Console: `%d{HH:mm:ss} [%t] %-5level %logger{36} - %msg%n`
- File: `%d{yyyy-MM-dd HH:mm:ss} %-5level %logger{36} - %msg%n`

**Logging Coverage:**
- Request handling trong MainController
- Login success/failure trong LoginController
- Errors trong CheckOutController

## Technology Stack

### Core Technologies

- **Java**: Backend language
- **Jakarta Servlet/JSP**: Web framework
- **Microsoft SQL Server**: Database
- **JDBC**: Database connectivity
- **JNDI**: Resource lookup

### Libraries và Dependencies

- **Log4j2** (2.21.1): Logging framework
- **Gson** (2.8.9): JSON processing (cho Google OAuth)
- **JSTL** (2.0.0): JSP Standard Tag Library
- **JavaEE API** (7.0): Enterprise Java APIs
- **SQL Server JDBC Driver** (sqljdbc4.jar)

### Build System

- **Apache Ant**: Build tool (build.xml)
- **NetBeans**: IDE và project structure

## Chức Năng Nghiệp Vụ

### User Management

- Đăng ký tài khoản mới
- Đăng nhập (với reCAPTCHA)
- Đăng nhập Google OAuth
- Tìm kiếm user
- Cập nhật thông tin user
- Xóa user (admin only)

### Product Management

- Xem danh sách sản phẩm (có phân trang)
- Thêm sản phẩm mới (admin)
- Cập nhật sản phẩm (admin)
- Xóa sản phẩm (admin)
- Tìm kiếm sản phẩm (theo ID hoặc tên)
- Quản lý tồn kho

### Shopping Cart

- Thêm sản phẩm vào giỏ hàng
- Xem giỏ hàng
- Cập nhật số lượng
- Xóa sản phẩm khỏi giỏ hàng
- Thanh toán

### Order Management

**Chức năng User:**
- Xem lịch sử đơn hàng
- Xem chi tiết đơn hàng
- Hủy đơn hàng

**Chức năng Admin:**
- Xem tất cả đơn hàng
- Xem chi tiết đơn hàng
- Xóa đơn hàng
- Tìm kiếm đơn hàng
- Thống kê: tổng đơn hàng, doanh thu

## Cài Đặt và Cấu Hình

### Yêu Cầu Hệ Thống

- Java Development Kit (JDK)
- Apache Tomcat hoặc Java EE application server
- Microsoft SQL Server
- NetBeans IDE (optional)

### Cấu Hình Database

1. Tạo database `UserManagement` trong SQL Server
2. Cấu hình DataSource trong `web/META-INF/context.xml`:
   ```xml
   <Resource auth="Container" 
             driverClassName="com.microsoft.sqlserver.jdbc.SQLServerDriver" 
             name="DBCon" 
             password="your_password" 
             type="javax.sql.DataSource" 
             url="jdbc:sqlserver://localhost:1433;databaseName=UserManagement" 
             username="your_username">
   </Resource>
   ```

### Cấu Hình reCAPTCHA

1. Đăng ký Google reCAPTCHA và lấy Secret Key
2. Cập nhật `SECRET_KEY` trong `VerifyUtils.java`

### Cấu Hình Logging

1. Cập nhật đường dẫn log files trong `src/java/log4j2.xml`
2. Đảm bảo thư mục logs tồn tại và có quyền ghi

### Build và Deploy

1. Build project bằng Apache Ant:
   ```bash
   ant build
   ```

2. Deploy WAR file lên application server

3. Đảm bảo các dependencies trong `web/WEB-INF/lib/` được include

## Cấu Trúc File

```
UserManagement-T3S3-JSP-DPZ/
├── build/              # Compiled classes
├── logs/               # Log files
├── nbproject/          # NetBeans project configuration
├── src/
│   ├── java/
│   │   ├── log4j2.xml
│   │   └── sample/     # Source code packages
│   └── conf/
├── web/                # Web resources
│   ├── *.jsp          # JSP pages
│   ├── META-INF/
│   │   └── context.xml # DataSource configuration
│   └── WEB-INF/
│       ├── lib/        # Dependencies
│       └── web.xml     # Web application configuration
├── build.xml           # Ant build script
└── lib/                # Project libraries
```

## Sử Dụng

### Đăng Nhập

1. Truy cập trang login
2. Nhập userID và password
3. Hoàn thành reCAPTCHA
4. Hệ thống sẽ redirect đến trang tương ứng dựa trên role:
   - Admin (AD): Trang quản trị
   - User (US): Trang người dùng

### Quản Lý Sản Phẩm (Admin)

1. Truy cập trang Product Management
2. Thêm/Sửa/Xóa sản phẩm
3. Tìm kiếm sản phẩm theo ID hoặc tên
4. Quản lý tồn kho

### Mua Hàng (User)

1. Duyệt sản phẩm trên trang Shopping
2. Thêm sản phẩm vào giỏ hàng
3. Xem và chỉnh sửa giỏ hàng
4. Thực hiện thanh toán

### Quản Lý Đơn Hàng

**User:**
- Xem lịch sử đơn hàng của mình
- Xem chi tiết từng đơn hàng
- Hủy đơn hàng nếu cần

**Admin:**
- Xem tất cả đơn hàng
- Xem thống kê doanh thu
- Quản lý đơn hàng

## Các Controller Chính

Hệ thống sử dụng Front Controller pattern với `MainController` điều hướng đến các controller sau:

- `LoginController`: Xử lý đăng nhập
- `LogoutController`: Xử lý đăng xuất
- `CreateController`: Tạo user mới
- `UpdateController`: Cập nhật user
- `DeleteController`: Xóa user
- `SearchController`: Tìm kiếm user
- `ShoppingPageController`: Hiển thị trang shopping
- `AddController`: Thêm sản phẩm vào giỏ hàng
- `ViewCartController`: Xem giỏ hàng
- `EditController`: Chỉnh sửa giỏ hàng
- `RemoveController`: Xóa sản phẩm khỏi giỏ hàng
- `CheckOutController`: Xử lý thanh toán
- `ViewOrderHistoryController`: Xem lịch sử đơn hàng
- `ViewOrderDetailController`: Xem chi tiết đơn hàng
- `ProductManagerController`: Quản lý sản phẩm (admin)
- `OrderManagerController`: Quản lý đơn hàng (admin)
- `LoginGoogleController`: Đăng nhập bằng Google OAuth

## Session Management

Hệ thống sử dụng HTTP Session để lưu trữ:

- `LOGIN_USER`: Thông tin user đã đăng nhập (UserDTO)
- `CART`: Giỏ hàng của user (Cart object)

Session timeout được cấu hình là 30 phút trong `web.xml`.

## License

Dự án này được phát triển cho mục đích học tập và nghiên cứu.

---

**Phiên bản:** 1.0  
**Ngày cập nhật:** 2024

