package com.university.grade;

public class PassFailGradeCalculator extends GradeCalculator {

    @Override
    public double calculateGPA(double score) {
        return score >= 60 ? 4.0 : 0.0;
    }

    @Override
    public String getGrade(double score) {
        return score >= 60 ? "Pass" : "Fail";
    }
}
