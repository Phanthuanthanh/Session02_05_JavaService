# BÀI 5: WEB SERVICE "THẦN ĐÈN"

## PHẦN 1: PHÂN TÍCH LOGIC

### 1. Thiết kế 3 Endpoint Điều ước (HTTP Methods phù hợp):
* **Điều ước 1 (Ước có việc làm - POST /api/genie/wishes/job):** Dùng `POST` vì đây là hành động tạo mới một tài nguyên (hồ sơ công việc).
* **Điều ước 2 (Ước đổi ngoại hình - PUT /api/genie/wishes/appearance):** Dùng `PUT` vì đây là hành động cập nhật/thay thế trạng thái diện mạo hiện tại.
* **Điều ước 3 (Ước nghe lời khuyên - GET /api/genie/wishes/wisdom):** Dùng `GET` vì đây chỉ là hành động lấy thông tin/lời khuyên ngẫu nhiên, không thay đổi dữ liệu hệ thống.

### 2. Lựa chọn HTTP Status Codes cho các tình huống:
* **Thành công:** Trả về `200 OK` (cho GET/PUT lời khuyên, ngoại hình) hoặc `201 Created` (cho POST tạo việc làm).
* **Hết lượt ước (Ước điều thứ 4):** Trả về `403 Forbidden` (Bị cấm do vi phạm giới hạn quyền của thần đèn).
* **Ước điều phạm quy (Ví dụ: Ước có thêm 100 điều ước):** Trả về `400 Bad Request` hoặc `422 Unprocessable Entity` kèm thông báo lỗi nghiệp vụ rõ ràng.

### 3. Giải pháp lưu trữ lịch sử:
* Sử dụng một mảng danh sách tạm thời `List<WishLog>` trong bộ nhớ (`In-Memory`). Mỗi khi có request gọi vào (dù thành công hay bị từ chối), hệ thống sẽ tự động tạo một bản ghi log chứa: tên điều ước, trạng thái (Thành công/Bị từ chối), lý do và thời gian, sau đó lưu vào danh sách này.