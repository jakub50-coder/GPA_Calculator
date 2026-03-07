package com.jakub.gpa_api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String firstName;

    @NotBlank
    @Column(nullable = false)
    private String lastName;

    @JsonManagedReference
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SemesterEntity> semesters = new ArrayList<>();

    public StudentEntity() {}

    public StudentEntity(String firstName, String lastName, List<SemesterEntity> semesters) {
        this.firstName = firstName;
        this.lastName = lastName;
        setSemesters(semesters);
    }

    public double getCumulativeGPA() {
        if (semesters.isEmpty()) {
            return 0.0;
        }
        double totalGradePoints = 0.0;
        double totalCredits = 0.0;
        for (SemesterEntity semester : semesters) {
            if (semester.getCourses() != null) {
                for (CourseEntity course : semester.getCourses()) {
                    if (course.getLetterGrade() != null) {
                        totalGradePoints += course.getLetterGrade().getGradePoints() * course.getCredits();
                        totalCredits += course.getCredits();
                    }
                }
            }
        }
        return totalCredits == 0.0 ? 0.0 : totalGradePoints / totalCredits;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<SemesterEntity> getSemesters() {
        return semesters;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSemesters(List<SemesterEntity> semesters) {
        this.semesters = semesters != null ? semesters : new ArrayList<>();
        for (SemesterEntity sem : this.semesters) {
            sem.setStudent(this);
        }
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + semesters.size() + " semesters)";
    }
}