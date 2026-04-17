package com.example.demo.exception;

import com.example.demo.model.ApiResponseError;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Xử lý lỗi tập trung cho toàn bộ ứng dụng.
 *
 * - Lỗi nghiệp vụ (4xx): trả về thông báo rõ ràng cho Client.
 * - Lỗi hệ thống (5xx): ghi log đầy đủ Stack Trace, chỉ trả về thông báo chung cho Client.
 *
 * Nguyên tắc: Client không bao giờ thấy Stack Trace - đó là thông tin nội bộ.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý lỗi nghiệp vụ: tài nguyên không tồn tại (404).
     * Đây là lỗi do người dùng gây ra, không cần log Stack Trace.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponseError handleResourceNotFoundException(
            ResourceNotFoundException e,
            HttpServletRequest request) {

        // Chỉ log ở mức WARN vì đây không phải lỗi hệ thống
        log.warn("Tài nguyên không tìm thấy - Path: {} - Message: {}",
                request.getRequestURI(), e.getMessage());

        return ApiResponseError.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(e.getMessage())
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Xử lý tất cả lỗi hệ thống không lường trước (500).
     *
     * ✅ YÊU CẦU CHÍNH CỦA BÀI TẬP:
     * - Dùng log.error("...", e) để ghi đầy đủ Stack Trace vào file log.
     * - Client chỉ nhận được thông báo chung, không lộ chi tiết lỗi.
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponseError handleGenericException(
            Exception e,
            HttpServletRequest request) {

        // ✅ Ghi đầy đủ Stack Trace vào log - tham số thứ 2 là Throwable
        // Log framework sẽ tự động in toàn bộ stack trace sau message
        log.error("Lỗi hệ thống xảy ra: ", e);

        // Thông báo chung - KHÔNG lộ thông tin kỹ thuật ra Client
        return ApiResponseError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Đã xảy ra lỗi hệ thống. Vui lòng liên hệ quản trị viên.")
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
    }
}
