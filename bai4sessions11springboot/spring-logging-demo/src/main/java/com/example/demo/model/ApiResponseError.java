package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Model trả về cho Client khi có lỗi xảy ra.
 * Che giấu thông tin chi tiết lỗi khỏi phía Client.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseError {

    private int status;
    private String message;
    private String path;
    private LocalDateTime timestamp;
}
