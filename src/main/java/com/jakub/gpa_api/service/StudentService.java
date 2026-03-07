package com.jakub.gpa_api.service;

import com.jakub.gpa_api.entity.StudentEntity;
import com.jakub.gpa_api.repository.StudentRepository;
import org.springframework.stereotype.Service;
import com.jakub.gpa_api.exception.StudentNotFoundException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentEntity createStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentEntity getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public StudentEntity getTopStudent() {
        return studentRepository.findAll()
                .stream()
                .max((s1, s2) -> Double.compare(s1.getCumulativeGPA(), s2.getCumulativeGPA()))
                .orElseThrow(() -> new RuntimeException("No students found"));
    }

    public void deleteStudent(Long id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        studentRepository.delete(student);
    }
}