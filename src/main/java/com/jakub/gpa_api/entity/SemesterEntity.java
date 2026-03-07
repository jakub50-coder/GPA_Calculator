package com.jakub.gpa_api.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "semesters")
public class SemesterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "semester", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseEntity> courses = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore
    private StudentEntity student;

    public SemesterEntity() {}

    public SemesterEntity(String name, List<CourseEntity> courses) {
        this.name = name;
        setCourses(courses);
    }

    public double getSemesterGPA() {
        if (courses == null || courses.isEmpty()) {
            return 0.0;
        }

        double totalGradePoints = 0.0;
        double totalCredits = 0.0;

        for (CourseEntity course : courses) {
            if (course.getLetterGrade() != null) {
                totalGradePoints += course.getLetterGrade().getGradePoints() * course.getCredits();
                totalCredits += course.getCredits();
            }
        }

        return totalCredits == 0.0 ? 0.0 : totalGradePoints / totalCredits;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<CourseEntity> getCourses() {
        return courses;
    }

    public StudentEntity getStudent() {
        return student;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setCourses(List<CourseEntity> courses) {
        this.courses = courses != null ? courses : new ArrayList<>();
        for (CourseEntity course : this.courses) {
            course.setSemester(this);
        }
    }

    public void setStudent(StudentEntity student) {
        this.student = student;
    }
    @Override
    public String toString() {
        return "Semester: " + name + ", Courses: " + courses.size();
    }
}