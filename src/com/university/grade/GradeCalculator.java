package com.university.grade;

public abstract class GradeCalculator {

    // score: raw numeric score
    public abstract double calculateGPA(double score);

    // convert GPA to grade string (optional)
    public abstract String getGrade(double score);
}
