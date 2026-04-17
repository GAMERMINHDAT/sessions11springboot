package com.example.patientlogging.controller;

import com.example.patientlogging.model.Patient;
import com.example.patientlogging.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller tiếp nhận request liên quan đến bệnh nhân
 *
 * @Slf4j: Lombok tự động tạo Logger
 * @RequiredArgsConstructor: Tự động tạo constructor inject PatientService
 */
@Slf4j
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    /**
     * API thêm bệnh nhân mới
     * POST /api/patients
     *
     * Body JSON mẫu:
     * {
     *   "name": "Nguyen Van A",
     *   "age": 30,
     *   "diagnosis": "Flu"
     * }
     */
    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody Patient patient) {

        log.info("===== Nhận request POST /api/patients =====");
        log.info("Thông tin bệnh nhân từ client: Tên={}, Tuổi={}", patient.getName(), patient.getAge());

        String result = patientService.addPatient(patient);

        log.info("Phản hồi trả về client: {}", result);
        log.info("===== Kết thúc xử lý request =====");

        return ResponseEntity.ok(result);
    }

    /**
     * Health check endpoint
     * GET /api/patients/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        log.info("Health check được gọi - Server đang hoạt động bình thường");
        return ResponseEntity.ok("Server is running!");
    }
}
