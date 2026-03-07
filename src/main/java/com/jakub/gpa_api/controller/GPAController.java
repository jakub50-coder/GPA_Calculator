package com.jakub.gpa_api.controller;

import com.jakub.gpa_api.entity.*;
import com.jakub.gpa_api.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/gpa")
public class GPAController {
    private final StudentService studentService;

    public GPAController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/student/{id}/gpa")
    public Map<String, Object> getStudentGPA(@PathVariable Long id) {
        StudentEntity student = studentService.getStudentById(id);
        double gpa = student.getCumulativeGPA();
        Map<String, Object> response = new HashMap<>();
        response.put("student", student.getFirstName() + " " + student.getLastName());
        response.put("cumulativeGPA", gpa);
        return response;
    }

    @GetMapping("/student/{studentId}/semester/{semesterId}/gpa")
    public Map<String, Object> getSemesterGPA(
            @PathVariable Long studentId,
            @PathVariable Long semesterId) {
        StudentEntity student = studentService.getStudentById(studentId);
        SemesterEntity semester = student.getSemesters().stream()
                .filter(s -> s.getId().equals(semesterId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Semester not found"));
        double gpa = semester.getSemesterGPA();
        Map<String, Object> response = new HashMap<>();
        response.put("student", student.getFirstName() + " " + student.getLastName());
        response.put("semester", semester.getName());
        response.put("semesterGPA", gpa);
        return response;
    }

    @PostMapping("/calculate")
    public Map<String, Object> calculateSemesterGPA(@RequestBody SemesterEntity semester) {
        double gpa = semester.getSemesterGPA();
        Map<String, Object> response = new HashMap<>();
        response.put("semester", semester.getName());
        response.put("semesterGPA", gpa);
        return response;
    }

    @PostMapping("/calculateCumulative")
    public Map<String, Object> calculateCumulativeGPA(@RequestBody StudentEntity student) {
        double gpa = student.getCumulativeGPA();
        Map<String, Object> response = new HashMap<>();
        response.put("student", student.getFirstName() + " " + student.getLastName());
        response.put("cumulativeGPA", gpa);
        return response;
    }
}