package com.jakub.gpa_api.repository;

import com.jakub.gpa_api.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}