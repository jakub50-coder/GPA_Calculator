package com.jakub.gpa_api.repository;

import com.jakub.gpa_api.entity.SemesterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SemesterRepository extends JpaRepository<SemesterEntity, Long> {
}