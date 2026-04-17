package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service demo các tình huống lỗi khác nhau.
 */
@Slf4j
@Service
public class CalculatorService {

    /**
     * Chia hai số - sẽ ném ArithmeticException khi divisor = 0.
     * Lỗi này không được bắt ở đây -> GlobalExceptionHandler sẽ xử lý.
     */
    public double divide(double dividend, double divisor) {
        log.info("Thực hiện phép chia: {} / {}", dividend, divisor);

        if (divisor == 0) {
            // Gây ra lỗi hệ thống (500) - sẽ được log đầy đủ stack trace
            throw new ArithmeticException("Không thể chia cho 0");
        }

        double result = dividend / divisor;
        log.info("Kết quả: {}", result);
        return result;
    }

    /**
     * Tìm người dùng theo ID - ném lỗi nghiệp vụ nếu không tìm thấy.
     */
    public String findUserById(Long id) {
        log.info("Tìm kiếm người dùng với ID: {}", id);

        // Giả lập: chỉ có user ID = 1
        if (id != 1L) {
            throw new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + id);
        }

        return "Nguyen Van A";
    }
}
