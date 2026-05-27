Phần 1 – Thiết kế API Spec
HTTP Method	Endpoint URL	Mô tả	Request Body / Param	Response
GET	/api/v1/trips	Lấy danh sách tất cả chuyến xe	Không có	Danh sách chuyến xe
GET	/api/v1/trips/{tripId}	Lấy chi tiết chuyến xe theo ID	tripId (@PathVariable)	Thông tin 1 chuyến xe
GET	/api/v1/trips/search?from=HaNoi&to=HCM	Tìm chuyến xe theo tuyến đường	from, to (@RequestParam)	Danh sách chuyến phù hợp
POST	/api/v1/bookings	Đặt vé mới	JSON thông tin vé	Vé đã tạo
DELETE	/api/v1/bookings/{bookingId}	Hủy vé theo ID	bookingId (@PathVariable)	Thông báo hủy vé
PUT	/api/v1/bookings/{bookingId}	Cập nhật thông tin hành khách	bookingId + JSON mới	Vé sau cập nhật
Chi tiết Request/Response
1. Lấy danh sách chuyến xe
   Request
   GET /api/v1/trips
   Response
   [
   {
   "tripId": "T001",
   "from": "Ha Noi",
   "to": "TP.HCM",
   "price": 500000
   }
   ]
2. Lấy chi tiết chuyến xe
   Request
   GET /api/v1/trips/T001
   Response
   {
   "tripId": "T001",
   "from": "Ha Noi",
   "to": "TP.HCM",
   "price": 500000
   }
3. Tìm chuyến xe theo tuyến
   Request
   GET /api/v1/trips/search?from=HaNoi&to=HCM
   Response
   [
   {
   "tripId": "T001",
   "from": "Ha Noi",
   "to": "TP.HCM"
   }
   ]
4. Đặt vé mới
   Request
   POST /api/v1/bookings
   Body
   {
   "tripId": "T001",
   "passengerName": "Nguyen Van A",
   "phone": "0901234567"
   }
   Response
   {
   "bookingId": "B001",
   "tripId": "T001",
   "passengerName": "Nguyen Van A",
   "phone": "0901234567",
   "status": "BOOKED"
   }
5. Hủy vé
   Request
   DELETE /api/v1/bookings/B001
   Response
   {
   "message": "Booking cancelled successfully"
   }
6. Cập nhật thông tin hành khách
   Request
   PUT /api/v1/bookings/B001
   Body
   {
   "passengerName": "Tran Van B",
   "phone": "0988888888"
   }
   Response
   {
   "bookingId": "B001",
   "passengerName": "Tran Van B",
   "phone": "0988888888"
   }
   Phần 2 – Giải thích quyết định thiết kế
1. Vì sao dùng GET cho lấy dữ liệu?

Các API:

GET /trips
GET /trips/{id}
GET /trips/search

đều chỉ đọc dữ liệu:

không tạo mới
không sửa
không xóa

=> dùng GET đúng chuẩn REST.

2. Vì sao dùng POST cho đặt vé?
   POST /bookings

vì:

đang tạo booking mới
server tự sinh bookingId
mỗi request tạo resource mới

=> đúng semantic của POST.

3. Vì sao dùng DELETE cho hủy vé?
   DELETE /bookings/{bookingId}

vì:

thao tác xóa resource
URL đại diện cho booking cụ thể

=> DELETE là method RESTful chuẩn.

4. Vì sao dùng PUT cho cập nhật thông tin?
   PUT /bookings/{bookingId}

vì:

cập nhật thông tin booking đã tồn tại
thay đổi dữ liệu passenger

PUT phù hợp cho update toàn bộ dữ liệu.

Endpoint phân vân nhất
PUT hay PATCH?

Có thể phân vân giữa:

PUT /bookings/{id}

và

PATCH /bookings/{id}
Lý do cuối cùng chọn PUT

Vì đề bài yêu cầu:

cập nhật thông tin hành khách

và bài học đang tập trung CRUD cơ bản REST API.

PUT dễ hiểu hơn cho beginner
phổ biến trong CRUD cơ bản
dùng khi gửi lại đầy đủ dữ liệu cần cập nhật
RESTful Design Principles đã áp dụng
Nguyên tắc	Áp dụng
Resource-based URL	/trips, /bookings
Dùng đúng HTTP Method	GET, POST, PUT, DELETE
Versioning	/api/v1
PathVariable cho ID	/trips/{tripId}
RequestParam cho filter/search	?from=&to=
JSON Response	Tất cả API trả JSON