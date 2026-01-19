package com.university.grade;

public class NumericGradeCalculator extends GradeCalculator {

    @Override
    public double calculateGPA(double score) {
        // scale 0-100 to 0-4
        return Math.min(4.0, score / 25.0);
    }

    @Override
    public String getGrade(double score) {
        return String.valueOf(score);
    }
}
