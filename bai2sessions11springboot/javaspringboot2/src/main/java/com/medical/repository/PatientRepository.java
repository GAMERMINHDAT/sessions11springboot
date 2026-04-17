package com.medical.repository;

import com.medical.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository tương tác với database thông qua JPA
 * Spring Data JPA tự động tạo các câu lệnh SQL từ tên method
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Spring tự tạo: SELECT * FROM patients WHERE name LIKE %keyword%
    List<Patient> findByNameContainingIgnoreCase(String name);

    // Spring tự tạo: SELECT * FROM patients WHERE diagnosis = ?
    List<Patient> findByDiagnosis(String diagnosis);

    // Spring tự tạo: SELECT * FROM patients WHERE age > ?
    List<Patient> findByAgeGreaterThan(int age);
}
