package com.university.grade;

import com.university.usermanagement.Student;
import com.university.course.Course;
import java.io.Serializable;

public class Grade implements Serializable {

    private static final long serialVersionUID = 1L;

    private Student student;
    private Course course;
    private double score;
    private String letter;

    public Grade(Student student, Course course, double score, String letter) {
        this.student = student;
        this.course = course;
        this.score = score;
        this.letter = letter;
    }

    // ===== Getters =====
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public double getScore() { return score; }
    public String getLetter() { return letter; }

    // ===== Setters =====
    public void setScore(double score) { this.score = score; }
    public void setLetter(String letter) { this.letter = letter; }
}
