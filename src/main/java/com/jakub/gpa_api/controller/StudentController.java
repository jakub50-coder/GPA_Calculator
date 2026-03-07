package com.jakub.gpa_api.controller;

import com.jakub.gpa_api.entity.StudentEntity;
import com.jakub.gpa_api.entity.SemesterEntity;
import com.jakub.gpa_api.exception.StudentNotFoundException;
import com.jakub.gpa_api.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentEntity createStudent(@RequestBody StudentEntity student) {
        return studentService.createStudent(student);
    }

    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);  // throws StudentNotFoundException if not found
    }

    @GetMapping("/{id}/gpa")
    public Map<String, Object> getStudentGPA(@PathVariable Long id) {
        StudentEntity student = studentService.getStudentById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("student", student.getFirstName() + " " + student.getLastName());
        response.put("cumulativeGPA", student.getCumulativeGPA());
        return response;
    }

    @GetMapping("/{studentId}/semester/{semesterId}/gpa")
    public Map<String, Object> getSemesterGPA(
            @PathVariable Long studentId,
            @PathVariable Long semesterId) {
        StudentEntity student = studentService.getStudentById(studentId);
        SemesterEntity semester = student.getSemesters().stream()
                .filter(s -> s.getId().equals(semesterId))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(semesterId));  // you could also make SemesterNotFoundException
        Map<String, Object> response = new HashMap<>();
        response.put("student", student.getFirstName() + " " + student.getLastName());
        response.put("semester", semester.getName());
        response.put("semesterGPA", semester.getSemesterGPA());
        return response;
    }

    @GetMapping("/highestGPA")
    public Map<String, Object> getHighestGPAStudent() {
        StudentEntity student = studentService.getAllStudents()
                .stream()
                .max(Comparator.comparingDouble(StudentEntity::getCumulativeGPA))
                .orElseThrow(() -> new RuntimeException("No students found"));
        Map<String, Object> response = new HashMap<>();
        response.put("firstName", student.getFirstName());
        response.put("lastName", student.getLastName());
        response.put("cumulativeGPA", student.getCumulativeGPA());
        return response;
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteStudent(@PathVariable Long id) {
        StudentEntity student = studentService.getStudentById(id); // throws exception if not found
        studentService.deleteStudent(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");
        return response;
    }
}