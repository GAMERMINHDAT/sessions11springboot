package com.example.patientlogging.model;

import lombok.Data;

/**
 * Model đại diện cho thông tin bệnh nhân
 * @Data: Lombok tự tạo getter, setter, toString, equals, hashCode
 */
@Data
public class Patient {

    private String name;       // Tên bệnh nhân
    private int age;           // Tuổi bệnh nhân
    private String diagnosis;  // Chẩn đoán bệnh
}
