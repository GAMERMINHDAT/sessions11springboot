package com.medical.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity Patient - ánh xạ với bảng PATIENTS trong database
 *
 * @Entity  : Đánh dấu đây là JPA Entity
 * @Table   : Tên bảng trong database
 * @Data    : Lombok tạo getter/setter/toString
 * @NoArgsConstructor / @AllArgsConstructor: Tạo constructor
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;        // Tên bệnh nhân

    @Column(nullable = false)
    private int age;            // Tuổi bệnh nhân

    @Column(nullable = false)
    private String diagnosis;   // Chẩn đoán bệnh

    @Column(name = "phone_number")
    private String phoneNumber; // Số điện thoại
}
