package com.example.demo.exception;

/**
 * Custom Exception cho các lỗi nghiệp vụ (Business Logic).
 * Ném ra khi người dùng thao tác sai, ví dụ: không tìm thấy tài nguyên.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
