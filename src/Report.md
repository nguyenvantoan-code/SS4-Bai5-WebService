Phần 1 – Phân tích lỗi

Junior dev viết:

@PostMapping("/products/{productId}")

public Product updateProduct(
@PathVariable String productId,
@RequestBody Product p) { ... }
Lỗi 1 — Sai HTTP Method

Đang cập nhật dữ liệu nhưng lại dùng:

@PostMapping

Trong RESTful API:

POST → tạo mới resource
PUT → cập nhật toàn bộ resource

Vì đây là update sản phẩm nên phải dùng:

@PutMapping
Lỗi 2 — Sai ngữ nghĩa RESTful

Endpoint:

/products/{productId}

đại diện cho một sản phẩm đã tồn tại.

Hành động trên resource có sẵn:

PUT /products/{id}

mới đúng chuẩn REST.

Nếu dùng POST:

POST /products/{id}

sẽ gây hiểu nhầm:

đang tạo mới?
hay update?
không đúng semantic HTTP.
Bonus lỗi tiềm ẩn

Nếu không kiểm tra productId tồn tại:

update sẽ lỗi logic
có thể tạo dữ liệu sai
hoặc update object không tồn tại