# 🏥 Medical Log Levels - Bài tập Quản lý Cấp độ Log

Bài thực hành cấu hình Log Levels với SLF4J, Hibernate SQL logging trong Spring Boot.

## 📋 Mục tiêu
- Phân biệt các cấp độ Log: TRACE → DEBUG → INFO → WARN → ERROR
- Cấu hình `logging.level` trong `application.properties`
- Xem câu lệnh SQL thực tế do Hibernate/JPA tạo ra

## 🛠️ Công nghệ sử dụng
- Java 17
- Spring Boot 3.2.0
- Gradle (Groovy DSL)
- Lombok + SLF4J
- Spring Data JPA + Hibernate
- H2 Database (in-memory)

## 🔑 Trọng tâm: Cấu hình Log Levels

```properties
# 1. Toàn bộ ứng dụng → INFO
logging.level.root=INFO

# 2. Hibernate/JPA → DEBUG (thấy SQL)
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.orm.jdbc.bind=TRACE

# 3. Package service → TRACE (thấy tất cả)
logging.level.com.medical.service=TRACE
```

## 🚀 Cách chạy

```bash
# Windows
gradlew.bat bootRun

# macOS / Linux
./gradlew bootRun
```

Server: `http://localhost:8080`  
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:medicaldb`)

## 📡 API Endpoints & Kết quả Console

### 1. Lấy tất cả bệnh nhân
```
GET http://localhost:8080/api/patients
```
**Console hiển thị SQL:**
```sql
select p1_0.id, p1_0.age, p1_0.diagnosis, p1_0.name, p1_0.phone_number
from patients p1_0
```

### 2. Tìm kiếm theo tên (thấy SQL LIKE)
```
GET http://localhost:8080/api/patients/search?name=Nguyen
```
**Console hiển thị SQL:**
```sql
select p1_0.id, p1_0.age, p1_0.diagnosis, p1_0.name, p1_0.phone_number
from patients p1_0
where lower(p1_0.name) like ? escape '\' -- '%nguyen%'
```

### 3. Tìm theo chẩn đoán
```
GET http://localhost:8080/api/patients/diagnosis?type=Flu
```

### 4. Thêm bệnh nhân (thấy SQL INSERT)
```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{"name":"Test Patient","age":25,"diagnosis":"Flu","phoneNumber":"0999999999"}'
```

## 📊 Bảng so sánh Log Levels

| Level | Hiển thị khi level là | Dùng cho |
|-------|----------------------|----------|
| TRACE | TRACE | Chi tiết từng bước, debug sâu |
| DEBUG | TRACE, DEBUG | SQL queries, giá trị biến |
| INFO  | TRACE, DEBUG, INFO | Sự kiện bình thường |
| WARN  | TRACE, DEBUG, INFO, WARN | Cảnh báo tiềm ẩn |
| ERROR | Tất cả | Lỗi nghiêm trọng |

## 📁 Cấu trúc project

```
javaspringboot/
├── .gitattributes
├── .gitignore
├── build.gradle
├── gradlew
├── gradlew.bat
├── settings.gradle
├── gradle/wrapper/
│   └── gradle-wrapper.properties
└── src/
    ├── main/
    │   ├── java/com/medical/
    │   │   ├── MedicalApplication.java
    │   │   ├── controller/PatientController.java  ← log INFO
    │   │   ├── model/Patient.java                 ← @Entity, @Table
    │   │   ├── repository/PatientRepository.java  ← JPA queries
    │   │   └── service/PatientService.java        ← log TRACE
    │   └── resources/
    │       ├── application.properties             ← ⭐ Cấu hình log levels
    │       └── data.sql                           ← Dữ liệu mẫu
    └── test/
        └── java/com/medical/
            └── MedicalApplicationTests.java
```
