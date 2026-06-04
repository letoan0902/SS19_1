# Phân tích TokenService

Trong đoạn code ban đầu, biến `ACCESS_TOKEN_EXPIRATION_MS` được cấu hình bằng `TimeUnit.SECONDS.toMillis(30)`, nghĩa là Access Token chỉ sống trong 30 giây.

Khi tạo token, hệ thống lấy thời điểm hiện tại `now`, sau đó tính `expiryDate` bằng `now.getTime() + ACCESS_TOKEN_EXPIRATION_MS`. Vì giá trị cộng thêm chỉ là 30 giây nên trường `expiration` của JWT cũng chỉ cách thời điểm phát hành 30 giây.

Sau 30 giây, phương thức `validateToken` sẽ parse token và phát hiện token đã hết hạn. Khi đó exception được bắt lại và phương thức trả về `false`, khiến người dùng phải đăng nhập lại.

Nguyên nhân gốc rễ là thời gian hết hạn Access Token không đúng yêu cầu nghiệp vụ. Yêu cầu là 15 phút, nhưng code đang đặt 30 giây. Cần đổi sang `TimeUnit.MINUTES.toMillis(15)` để token hết hạn sau đúng 15 phút.
