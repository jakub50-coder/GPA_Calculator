package com.jakub.gpa_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.jakub.gpa_api.entity.*;
import java.util.*;

public class StudentTest {
    @Test
    void testCumulativeGPA() {

        CourseEntity c1 = new CourseEntity();
        c1.setName("Data Structures");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.A);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Physics 1");
        c2.setCredits(4);
        c2.setLetterGrade(LetterGrade.A_Minus);

        CourseEntity c3 = new CourseEntity();
        c3.setName("Cyber Security");
        c3.setCredits(3);
        c3.setLetterGrade(LetterGrade.B);

        CourseEntity c4 = new CourseEntity();
        c4.setName("Cryptography");
        c4.setCredits(3);
        c4.setLetterGrade(LetterGrade.B_Minus);

        CourseEntity c5 = new CourseEntity();
        c5.setName("Software Engineering");
        c5.setCredits(3);
        c5.setLetterGrade(LetterGrade.A);

        List<CourseEntity> courses1 = Arrays.asList(c1, c2, c3, c4, c5);

        SemesterEntity semester1 = new SemesterEntity();
        semester1.setName("Fall 2024");
        semester1.setCourses(courses1);

        for (CourseEntity c : courses1) {
            c.setSemester(semester1);
        }

        CourseEntity c6 = new CourseEntity();
        c6.setName("Algorithms");
        c6.setCredits(3);
        c6.setLetterGrade(LetterGrade.A);

        CourseEntity c7 = new CourseEntity();
        c7.setName("Linear Algebra");
        c7.setCredits(4);
        c7.setLetterGrade(LetterGrade.B_Plus);

        CourseEntity c8 = new CourseEntity();
        c8.setName("Operating Systems");
        c8.setCredits(3);
        c8.setLetterGrade(LetterGrade.B);

        CourseEntity c9 = new CourseEntity();
        c9.setName("Databases");
        c9.setCredits(3);
        c9.setLetterGrade(LetterGrade.A_Minus);

        CourseEntity c10 = new CourseEntity();
        c10.setName("Discrete Math");
        c10.setCredits(3);
        c10.setLetterGrade(LetterGrade.A);

        List<CourseEntity> courses2 = Arrays.asList(c6, c7, c8, c9, c10);

        SemesterEntity semester2 = new SemesterEntity();
        semester2.setName("Spring 2025");
        semester2.setCourses(courses2);

        for (CourseEntity c : courses2) {
            c.setSemester(semester2);
        }

        StudentEntity student = new StudentEntity();
        student.setFirstName("Jakub");
        student.setLastName("Cholko");

        List<SemesterEntity> semesters = Arrays.asList(semester1, semester2);
        student.setSemesters(semesters);

        for (SemesterEntity s : semesters) {
            s.setStudent(student);
        }

        assertEquals(3.54, student.getCumulativeGPA(), 0.01);
    }

    @Test
    void testSingleSemesterCumulativeGPA() {

        CourseEntity c1 = new CourseEntity();
        c1.setName("Algorithms");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.A);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Operating Systems");
        c2.setCredits(3);
        c2.setLetterGrade(LetterGrade.B);

        CourseEntity c3 = new CourseEntity();
        c3.setName("Databases");
        c3.setCredits(3);
        c3.setLetterGrade(LetterGrade.A_Minus);

        CourseEntity c4 = new CourseEntity();
        c4.setName("Discrete Math");
        c4.setCredits(3);
        c4.setLetterGrade(LetterGrade.A);

        CourseEntity c5 = new CourseEntity();
        c5.setName("Linear Algebra");
        c5.setCredits(3);
        c5.setLetterGrade(LetterGrade.B_Plus);

        List<CourseEntity> courses = Arrays.asList(c1, c2, c3, c4, c5);

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Fall 2024");
        semester.setCourses(courses);

        for (CourseEntity c : courses) {
            c.setSemester(semester);
        }

        StudentEntity student = new StudentEntity();
        student.setFirstName("Jakub");
        student.setLastName("Cholko");

        student.setSemesters(Arrays.asList(semester));
        semester.setStudent(student);

        assertEquals(semester.getSemesterGPA(), student.getCumulativeGPA(), 0.01);
    }

    @Test
    void testAllFStudentGPA() {

        List<CourseEntity> courses = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            CourseEntity c = new CourseEntity();
            c.setName("Class" + i);
            c.setCredits(3);
            c.setLetterGrade(LetterGrade.F);
            courses.add(c);
        }

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Fall 2024");
        semester.setCourses(courses);

        for (CourseEntity c : courses) {
            c.setSemester(semester);
        }

        StudentEntity student = new StudentEntity();
        student.setFirstName("Jakub");
        student.setLastName("Cholko");

        student.setSemesters(Arrays.asList(semester));
        semester.setStudent(student);

        assertEquals(0.0, student.getCumulativeGPA(), 0.01);
    }

    @Test
    void testZeroCreditStudentReturnsZero() {

        CourseEntity c1 = new CourseEntity();
        c1.setName("Class1");
        c1.setCredits(0);
        c1.setLetterGrade(LetterGrade.A);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Class2");
        c2.setCredits(0);
        c2.setLetterGrade(LetterGrade.B);

        List<CourseEntity> courses = Arrays.asList(c1, c2);

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Fall 2024");
        semester.setCourses(courses);

        for (CourseEntity c : courses) {
            c.setSemester(semester);
        }

        StudentEntity student = new StudentEntity();
        student.setFirstName("Jakub");
        student.setLastName("Cholko");

        student.setSemesters(Arrays.asList(semester));
        semester.setStudent(student);

        assertEquals(0.0, student.getCumulativeGPA(), 0.01);
    }
}