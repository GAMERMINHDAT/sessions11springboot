# 🏥 Patient Logging - Bài tập SLF4J & Lombok

Bài thực hành triển khai Logging cơ bản với SLF4J và Lombok trong Spring Boot.

## 📋 Mục tiêu
- Tích hợp Lombok vào Spring Boot project (Gradle)
- Sử dụng `@Slf4j` để ghi log trong Controller và Service
- Ghi log `INFO` khi thêm bệnh nhân
- Ghi log `WARN` khi tuổi bệnh nhân > 120

## 🛠️ Công nghệ sử dụng
- Java 17
- Spring Boot 3.2.0
- Gradle (Groovy DSL)
- Lombok + SLF4J

## 🚀 Cách chạy

```bash
# Windows
gradlew.bat bootRun

# macOS / Linux
./gradlew bootRun
```

Server khởi động tại: `http://localhost:8080`

## 📡 API Endpoints

### Thêm bệnh nhân (POST)
```bash
# Tuổi bình thường → chỉ có INFO
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{"name": "Nguyen Van A", "age": 30, "diagnosis": "Flu"}'

# Tuổi > 120 → có WARN
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{"name": "Tran Thi B", "age": 150, "diagnosis": "Unknown"}'
```

### Health Check (GET)
```
GET http://localhost:8080/api/patients/health
```

## 📊 Kết quả Console mong đợi

**Khi tuổi hợp lệ (≤ 120):**
```
2024-01-15 10:30:01 [ INFO] PatientController - ===== Nhận request POST /api/patients =====
2024-01-15 10:30:01 [ INFO] PatientController - Thông tin bệnh nhân từ client: Tên=Nguyen Van A, Tuổi=30
2024-01-15 10:30:01 [ INFO] PatientService    - Đang xử lý thêm bệnh nhân: [Tên: Nguyen Van A, ...]
2024-01-15 10:30:01 [ INFO] PatientService    - Bệnh nhân 'Nguyen Van A' đã được thêm thành công.
2024-01-15 10:30:01 [ INFO] PatientController - ===== Kết thúc xử lý request =====
```

**Khi tuổi > 120 (có WARN):**
```
2024-01-15 10:30:15 [ INFO] PatientController - ===== Nhận request POST /api/patients =====
2024-01-15 10:30:15 [ INFO] PatientService    - Đang xử lý thêm bệnh nhân: [Tên: Tran Thi B, Tuổi: 150, ...]
2024-01-15 10:30:15 [ WARN] PatientService    - CẢNH BÁO - Tuổi bệnh nhân 'Tran Thi B' không hợp lệ: 150 tuổi (vượt quá giới hạn 120 tuổi)
2024-01-15 10:30:15 [ INFO] PatientService    - Bệnh nhân 'Tran Thi B' đã được thêm thành công.
```

## 📁 Cấu trúc project
```
javaspringboot/
├── .gitattributes
├── .gitignore
├── build.gradle                          ← Gradle config + dependencies
├── gradlew                               ← Gradle wrapper (Linux/Mac)
├── gradlew.bat                           ← Gradle wrapper (Windows)
├── settings.gradle
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
└── src/
    ├── main/
    │   ├── java/com/example/patientlogging/
    │   │   ├── PatientLoggingApplication.java
    │   │   ├── controller/
    │   │   │   └── PatientController.java   ← @Slf4j, log INFO
    │   │   ├── model/
    │   │   │   └── Patient.java             ← @Data
    │   │   └── service/
    │   │       └── PatientService.java      ← @Slf4j, log INFO + WARN
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/example/patientlogging/
            └── PatientLoggingApplicationTests.java
```

## 🔑 Annotation quan trọng

| Annotation | Ý nghĩa |
|---|---|
| `@Slf4j` | Tự tạo biến `log` để ghi log |
| `@Data` | Tự động tạo getter/setter/toString |
| `@RequiredArgsConstructor` | Tự động inject dependency qua constructor |
| `@RestController` | Đánh dấu là REST Controller |
| `@Service` | Đánh dấu là Service layer |

## 📤 Nộp bài
1. Push code lên GitHub
2. Dán link repository vào hệ thống nộp bài
