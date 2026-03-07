package com.jakub.gpa_api;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.jakub.gpa_api.entity.*;
import com.jakub.gpa_api.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
public class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private StudentEntity student1;
    private StudentEntity student2;

    @BeforeEach
    void setup() {
        studentRepository.deleteAll();

        CourseEntity c1 = new CourseEntity();
        c1.setName("Data Structures");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.A);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Physics");
        c2.setCredits(4);
        c2.setLetterGrade(LetterGrade.B);

        SemesterEntity s1 = new SemesterEntity();
        s1.setName("Fall 2025");
        s1.setCourses(Arrays.asList(c1, c2));
        c1.setSemester(s1);
        c2.setSemester(s1);

        student1 = new StudentEntity();
        student1.setFirstName("Jakub");
        student1.setLastName("Cholko");
        student1.setSemesters(Arrays.asList(s1));
        s1.setStudent(student1);

        // Student 2 (higher GPA)
        CourseEntity c3 = new CourseEntity();
        c3.setName("Algorithms");
        c3.setCredits(3);
        c3.setLetterGrade(LetterGrade.A);

        CourseEntity c4 = new CourseEntity();
        c4.setName("Software Engineering");
        c4.setCredits(3);
        c4.setLetterGrade(LetterGrade.A);

        SemesterEntity s2 = new SemesterEntity();
        s2.setName("Spring 2026");
        s2.setCourses(Arrays.asList(c3, c4));
        c3.setSemester(s2);
        c4.setSemester(s2);

        student2 = new StudentEntity();
        student2.setFirstName("Alice");
        student2.setLastName("Smith");
        student2.setSemesters(Arrays.asList(s2));
        s2.setStudent(student2);

        studentRepository.saveAll(Arrays.asList(student1, student2));
    }

    @Test
    void testDeleteStudent() throws Exception {
        mockMvc.perform(delete("/api/students/{id}", student1.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Student deleted successfully"));
        mockMvc.perform(get("/api/students/{id}", student1.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetHighestGPAStudent() throws Exception {
        mockMvc.perform(get("/api/students/highestGPA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Alice"))
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.cumulativeGPA").value(4.0));
    }
}