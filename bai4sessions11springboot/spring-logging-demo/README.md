# Spring Boot - Logging trong Exception Handling tập trung

## Mô tả bài tập

Dự án demo cách tích hợp **Logging** vào **Exception Handling tập trung** với Spring Boot.

### Nguyên tắc cốt lõi

| Phía | Nhận được gì? |
|------|---------------|
| **Client** | `ApiResponseError` - thông báo chung, không lộ kỹ thuật |
| **File Log** | Stack Trace đầy đủ để debug |

---

## Cấu trúc project

```
src/main/java/com/example/demo/
├── DemoApplication.java
├── controller/
│   └── DemoController.java        # Các API demo
├── exception/
│   ├── GlobalExceptionHandler.java  ⭐ (File chính - log.error với stack trace)
│   └── ResourceNotFoundException.java
├── model/
│   └── ApiResponseError.java      # Cấu trúc response lỗi trả về Client
└── service/
    └── CalculatorService.java     # Logic nghiệp vụ
```

---

## Điểm mấu chốt - `GlobalExceptionHandler.java`

```java
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Xử lý lỗi hệ thống (500)
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponseError handleGenericException(Exception e, HttpServletRequest request) {

        // ✅ Ghi đầy đủ Stack Trace vào log
        log.error("Lỗi hệ thống xảy ra: ", e);

        // ✅ Client chỉ nhận thông báo chung - không lộ stack trace
        return ApiResponseError.builder()
                .status(500)
                .message("Đã xảy ra lỗi hệ thống. Vui lòng liên hệ quản trị viên.")
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
    }
}
```

---

## Cách chạy

```bash
./gradlew bootRun
```

## Test API

### 1. Gây lỗi 500 - Chia cho 0

```
GET http://localhost:8080/api/divide?dividend=10&divisor=0
```

**Client nhận:**
```json
{
  "status": 500,
  "message": "Đã xảy ra lỗi hệ thống. Vui lòng liên hệ quản trị viên.",
  "path": "/api/divide",
  "timestamp": "2026-04-16T20:00:00"
}
```

**Log file hiển thị:**
```
2026-04-16 20:00:00 [http-nio-8080-exec-1] ERROR c.e.d.exception.GlobalExceptionHandler - Lỗi hệ thống xảy ra: 
java.lang.ArithmeticException: Không thể chia cho 0
	at com.example.demo.service.CalculatorService.divide(CalculatorService.java:25)
	at com.example.demo.controller.DemoController.divide(DemoController.java:...)
	...
```

### 2. Gây lỗi 404 - Không tìm thấy tài nguyên

```
GET http://localhost:8080/api/users/99
```

**Client nhận:**
```json
{
  "status": 404,
  "message": "Không tìm thấy người dùng với ID: 99",
  "path": "/api/users/99",
  "timestamp": "2026-04-16T20:00:00"
}
```

### 3. Gây lỗi NullPointerException

```
GET http://localhost:8080/api/system-error
```

### 4. Thành công

```
GET http://localhost:8080/api/divide?dividend=10&divisor=2   → 5.0
GET http://localhost:8080/api/users/1                        → "Nguyen Van A"
```

---

## Công nghệ sử dụng

- Java 17
- Spring Boot 3.2.0
- Lombok (`@Slf4j`, `@Data`, `@Builder`)
- Gradle
