# Coffee Management (Spring Boot Learning Project)

## Stack công nghệ sử dụng
- Spring Boot / Spring MVC
- Spring Data JPA (`JpaRepository`) để thao tác database (CRUD)
- Thymeleaf để render giao diện động từ server
- Bootstrap 5 để làm giao diện bảng và form
- Jakarta Validation (`@Valid`, `@NotBlank`, `@Size`, `@Min`, ...)
- HTTP Session login (tự xử lý, chưa dùng Spring Security)
- `CommandLineRunner` (DataInitializer) để seed dữ liệu mẫu lúc app khởi động

## Chức năng đã hoàn thành
- Đăng nhập / đăng xuất bằng session:
    - Kiểm tra tài khoản qua `AccountService` (tìm theo email, kiểm tra mật khẩu, chặn tài khoản không hợp lệ theo `role`).
    - Nếu đăng nhập thành công thì lưu user vào `HttpSession`; logout sẽ xoá session và quay lại `/login`.
- CRUD Sản phẩm (`Product`):
    - Xem danh sách sản phẩm (`GET /products`)
    - Tạo mới sản phẩm (`GET /products/new` để mở form, `POST /products/save` để lưu)
    - Chỉnh sửa sản phẩm (`GET /products/edit/{id}`)
    - Xoá sản phẩm (`GET /products/delete/{id}`)
- Gắn sản phẩm với danh mục (`Category`) theo quan hệ `ManyToOne`:
    - Trong form tạo/sửa sản phẩm có dropdown chọn Category từ danh sách category có sẵn.
    - Trong trang danh sách sản phẩm hiển thị luôn tên Category của từng Product.
- Validation dữ liệu đầu vào:
    - Sử dụng `@Valid` trong controller và các annotation như `@NotBlank`, `@Size`, `@Min`, ...
    - Nếu người dùng nhập sai (ví dụ ID không đúng độ dài, giá âm, tên trống...), form sẽ hiển thị lỗi cụ thể ngay dưới từng trường thông qua `th:errors`.
- Giao diện hiện có:
    - `login.html`: form đăng nhập
    - `list-products.html`: bảng hiển thị đầy đủ `id`, `name`, `quantity`, `price`, `category`, kèm nút Update/Delete
    - `form-product.html`: form tạo/sửa sản phẩm (Bootstrap + Thymeleaf), có hiển thị lỗi validation
- Ứng dụng có `DataInitializer` để tự tạo dữ liệu mẫu cho `Category` và `Product` khi chạy lần đầu, giúp test nhanh mà không cần nhập tay.

## Kiến trúc phân tầng
- **Entity (JPA models)**
    - `Product`: gồm `id`, `name`, `quantity`, `price`, và `cate` (mỗi sản phẩm thuộc một `Category`).
        - Có annotation validation trực tiếp trên field, ví dụ ràng buộc độ dài `id`, giá trị tối thiểu cho số lượng/giá bán.
    - `Category`: gồm `id`, `name`, `description`, và quan hệ 1-nhiều (`@OneToMany`) với `Product`.
    - `Account`: gồm `id`, `email`, `password`, `role` → dùng để đăng nhập và check quyền cơ bản.
- **Repository (DAO layer)**
    - `ProductRepository`, `CategoryRepository`, `AccountRepository`
    - Tất cả extends `JpaRepository`, nên có sẵn CRUD (`findAll`, `save`, `deleteById`, ...).
    - `AccountRepository` có custom method như `findByEmail(String email)` để phục vụ đăng nhập.
- **Service (Business logic layer)**
    - `ProductService`, `CategoryService`, `AccountService`
    - Chịu trách nhiệm xử lý nghiệp vụ thay vì để controller gọi repo trực tiếp:
        - `ProductService`: lấy danh sách sản phẩm, lấy sản phẩm theo id, lưu sản phẩm (create / update), xóa sản phẩm.
        - `CategoryService`: lấy danh sách category để đổ vào dropdown, lưu category.
        - `AccountService`: xác thực đăng nhập (tìm account theo email, kiểm tra mật khẩu, kiểm tra `role`), dùng để quyết định có cho đăng nhập hay không.
- **Controller (Web layer)**
    - `AuthController`:
        - `GET /login`: trả về trang đăng nhập.
        - `POST /auth`: nhận `email` và `password`, kiểm tra qua `AccountService`.
            - Nếu thất bại: trả lại trang login với thông báo lỗi (`error`).
            - Nếu thành công: lưu thông tin user vào session và redirect sang `/products`.
        - `GET /logout`: xoá session, quay về `/login`.
    - `ProductController`:
        - `GET /products`: hiển thị danh sách tất cả sản phẩm.
        - `GET /products/new`: mở form tạo sản phẩm mới (kèm danh sách category).
        - `GET /products/edit/{id}`: mở form chỉnh sửa sản phẩm đã có.
        - `POST /products/save`: nhận dữ liệu form bind vào `Product` với `@Valid`; nếu có lỗi validation thì trả lại form và hiển thị lỗi, nếu hợp lệ thì lưu vào DB và redirect về `/products`.
        - `GET /products/delete/{id}`: xóa sản phẩm theo id và redirect về danh sách.
    - Các controller trả về tên view Thymeleaf (không trả JSON), nên đây là app Spring MVC render server-side.
- **View (Thymeleaf templates)**
    - `login.html`
    - `list-products.html`
    - `form-product.html`
    - Các view dùng `th:each`, `th:field`, `th:errors`, `th:text`, ... để bind dữ liệu qua model và phản hồi lỗi validation.

## Hạn chế / Hướng phát triển tiếp theo
- **Bảo mật / đăng nhập**
    - Login hiện tại do mình tự viết: mật khẩu chưa mã hoá và chưa dùng Spring Security.
    - Cần bổ sung mã hoá mật khẩu (BCrypt), phân quyền theo `role`, và chặn các URL nội bộ.
- **Bảo vệ route**
    - Hiện tại `/products/**` chưa bị chặn cho user chưa đăng nhập.
    - Bước tiếp theo: dùng Spring Security hoặc interceptor để yêu cầu đăng nhập trước khi truy cập CRUD.
- **Phương thức xoá**
    - Đang xoá sản phẩm bằng `GET /products/delete/{id}`.
    - Nên chuyển sang `DELETE` (hoặc ít nhất là POST với `_method=DELETE`) để tránh tình trạng chỉ cần click link là xóa, và để đúng semantics REST hơn.
- **Xử lý lỗi khi id không tồn tại**
    - Khi chỉnh sửa hoặc xóa sản phẩm theo id không tồn tại, code hiện có thể gọi `.get()` trực tiếp trên `Optional`, dễ gây exception.
    - Cần thêm xử lý “not found” rõ ràng (ví dụ trả về trang 404 thân thiện hoặc báo lỗi trong giao diện).
- **Chưa expose REST API JSON**
    - Hiện ứng dụng trả về view Thymeleaf, chưa có API JSON.
    - Bước phát triển tiếp: tạo một `@RestController` với các endpoint như:
        - `GET /api/products`
        - `GET /api/products/{id}`
        - `POST /api/products`
        - `PUT /api/products/{id}`
        - `DELETE /api/products/{id}`
    - Việc này cho phép test CRUD bằng Postman và mở đường tách frontend (React/Vue) nếu muốn sau này.
