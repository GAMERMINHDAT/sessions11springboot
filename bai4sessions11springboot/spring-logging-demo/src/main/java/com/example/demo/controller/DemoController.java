package com.example.demo.controller;

import com.example.demo.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller demo 3 tình huống:
 * 1. Thành công bình thường
 * 2. Lỗi hệ thống (500) - chia cho 0 -> log.error() với stack trace
 * 3. Lỗi nghiệp vụ (404) - không tìm thấy tài nguyên
 */
@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DemoController {

    private final CalculatorService calculatorService;

    /**
     * GET /api/divide?dividend=10&divisor=2
     * Thử với divisor=0 để thấy lỗi 500 và log stack trace
     */
    @GetMapping("/divide")
    public ResponseEntity<Double> divide(
            @RequestParam double dividend,
            @RequestParam double divisor) {

        log.info("Nhận yêu cầu chia: {} / {}", dividend, divisor);
        double result = calculatorService.divide(dividend, divisor);
        return ResponseEntity.ok(result);
    }

    /**
     * GET /api/users/1  -> thành công
     * GET /api/users/99 -> lỗi 404
     */
    @GetMapping("/users/{id}")
    public ResponseEntity<String> getUser(@PathVariable Long id) {
        log.info("Nhận yêu cầu lấy thông tin user ID: {}", id);
        String user = calculatorService.findUserById(id);
        return ResponseEntity.ok(user);
    }

    /**
     * GET /api/system-error
     * Gây ra lỗi bất ngờ (NullPointerException) để demo logging
     */
    @GetMapping("/system-error")
    public ResponseEntity<String> triggerSystemError() {
        log.info("Nhận yêu cầu gây lỗi hệ thống demo");

        // Gây ra NullPointerException - lỗi bất ngờ
        String text = null;
        return ResponseEntity.ok(text.toUpperCase()); // NPE ở đây
    }
}
