package com.jakub.gpa_api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum LetterGrade {
    @JsonProperty("A")
    A(4.0),

    @JsonProperty("A-")
    A_Minus(3.7),

    @JsonProperty("B+")
    B_Plus(3.3),

    @JsonProperty("B")
    B(3.0),

    @JsonProperty("B-")
    B_Minus(2.7),

    @JsonProperty("C+")
    C_Plus(2.3),

    @JsonProperty("C")
    C(2.0),

    @JsonProperty("C-")
    C_Minus(1.7),

    @JsonProperty("D")
    D(1.0),

    @JsonProperty("F")
    F(0.0);

    private final double gradePoints;

    LetterGrade(double gradePoints) {
        this.gradePoints = gradePoints;
    }

    public double getGradePoints() {
        return gradePoints;
    }
}