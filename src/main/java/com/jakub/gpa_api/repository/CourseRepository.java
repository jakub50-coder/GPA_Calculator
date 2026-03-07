package com.jakub.gpa_api.repository;

import com.jakub.gpa_api.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
}