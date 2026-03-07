package com.jakub.gpa_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.jakub.gpa_api.entity.*;
import com.jakub.gpa_api.entity.LetterGrade;
import java.util.*;

public class SemesterTest {
    @Test
    void testSemesterGPA(){
        List<CourseEntity> courses = new ArrayList<>();
         CourseEntity c1 = new CourseEntity();
         c1.setName("data Structures");
         c1.setCredits(3);
         c1.setLetterGrade(LetterGrade.A);

         CourseEntity c2 = new CourseEntity();
         c2.setName("Physics");
         c2.setCredits(4);
         c2.setLetterGrade(LetterGrade.B);

         CourseEntity c3 = new CourseEntity();
         c3.setName("Calculus 1");
         c3.setCredits(3);
         c3.setLetterGrade(LetterGrade.C);

         CourseEntity c4 = new CourseEntity();
         c4.setName("Introduction to Java");
         c4.setCredits(3);
         c4.setLetterGrade(LetterGrade.A_Minus);

         CourseEntity c5 = new CourseEntity();
         c5.setName("Cytography");
         c5.setCredits(3);
         c5.setLetterGrade(LetterGrade.A);

         courses.addAll(Arrays.asList(c1,c2,c3,c4,c5));

         SemesterEntity semester = new SemesterEntity();
         semester.setName("Fall 2025");
         semester.setCourses(courses);

         for(CourseEntity course: courses){
             course.setSemester(semester);
         }
        double gpa = semester.getSemesterGPA();
        assertEquals(3.32,gpa,0.01);
    }

    @Test
    void testEmptySemesterGPA() {
        SemesterEntity semester = new SemesterEntity();
        semester.setName("Spring 2025");
        semester.setCourses(new ArrayList<>());
        assertEquals(0.0, semester.getSemesterGPA(), 0.01);
    }

    @Test
    void testSingleCourseGPA(){
        List<CourseEntity> courses = new ArrayList<>();
        CourseEntity c1 = new CourseEntity();
        c1.setName("Stats 1");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.A);

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Spring 2024");
        courses.add(c1);
        semester.setCourses(courses);

        for(CourseEntity course: courses){
            course.setSemester(semester);
        }
        double gpa = semester.getSemesterGPA();
        assertEquals(4.00,gpa,0.01);
    }
    @Test
    void testAllAGPA(){
        List<CourseEntity> courses = new ArrayList<>();
        CourseEntity c1 = new CourseEntity();
        c1.setName("data Structures");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.A);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Physics");
        c2.setCredits(4);
        c2.setLetterGrade(LetterGrade.A);

        CourseEntity c3 = new CourseEntity();
        c3.setName("Calculus 1");
        c3.setCredits(3);
        c3.setLetterGrade(LetterGrade.A);

        CourseEntity c4 = new CourseEntity();
        c4.setName("Introduction to Java");
        c4.setCredits(3);
        c4.setLetterGrade(LetterGrade.A);

        CourseEntity c5 = new CourseEntity();
        c5.setName("Cytography");
        c5.setCredits(3);
        c5.setLetterGrade(LetterGrade.A);

        courses.addAll(Arrays.asList(c1,c2,c3,c4,c5));

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Fall 2025");
        semester.setCourses(courses);

        for(CourseEntity course: courses){
            course.setSemester(semester);
        }
        double gpa = semester.getSemesterGPA();
        assertEquals(4.0,gpa,0.01);
    }

    @Test
    void testALLFGPA(){
        List<CourseEntity> courses = new ArrayList<>();
        CourseEntity c1 = new CourseEntity();
        c1.setName("data Structures");
        c1.setCredits(3);
        c1.setLetterGrade(LetterGrade.F);

        CourseEntity c2 = new CourseEntity();
        c2.setName("Physics");
        c2.setCredits(4);
        c2.setLetterGrade(LetterGrade.F);

        CourseEntity c3 = new CourseEntity();
        c3.setName("Calculus 1");
        c3.setCredits(3);
        c3.setLetterGrade(LetterGrade.F);

        CourseEntity c4 = new CourseEntity();
        c4.setName("Introduction to Java");
        c4.setCredits(3);
        c4.setLetterGrade(LetterGrade.F);

        CourseEntity c5 = new CourseEntity();
        c5.setName("Cytography");
        c5.setCredits(3);
        c5.setLetterGrade(LetterGrade.F);

        courses.addAll(Arrays.asList(c1,c2,c3,c4,c5));

        SemesterEntity semester = new SemesterEntity();
        semester.setName("Fall 2025");
        semester.setCourses(courses);

        for(CourseEntity course: courses){
            course.setSemester(semester);
        }
        double gpa = semester.getSemesterGPA();
        assertEquals(0.0,gpa,0.01);
    }

    @Test
    void testZeroHourGPA() {
        List<CourseEntity> courses = Arrays.asList(
                new CourseEntity("Data Structures", 0, LetterGrade.A),
                new CourseEntity("Intro to DB", 0, LetterGrade.C),
                new CourseEntity("Java Internship", 0, LetterGrade.B_Minus)
        );
        SemesterEntity semester = new SemesterEntity("Spring 2023", courses);
        assertEquals(0.0, semester.getSemesterGPA(), 0.01);
    }
}
