package com.university.grade;

import com.university.usermanagement.Student;
import com.university.course.Course;
import java.util.*;

public class GradeService {

    private List<Grade> grades;

    public GradeService() {
        grades = new ArrayList<>();
    }

    // Assign grade to a student for a course
    public void assignGrade(Student student, Course course, double score) {

        // Prevent duplicate grade entries
        for (Grade g : grades) {
            if (g.getStudent().getId().equals(student.getId()) &&
                g.getCourse().getCourseCode().equals(course.getCourseCode())) {
                System.out.println("Grade already exists for this course.");
                return;
            }
        }

        String letter = calculateLetterGrade(score);
        Grade grade = new Grade(student, course, score, letter);
        grades.add(grade);

        System.out.println(
            "Grade assigned: " + student.getName() + " - " +
            course.getCourseCode() + " = " + score + " (" + letter + ")"
        );
    }

    // Letter grade logic
    private String calculateLetterGrade(double score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    // Get grades for a student
    public List<Grade> getGrades(Student student) {
        List<Grade> studentGrades = new ArrayList<>();
        for (Grade g : grades) {
            if (g.getStudent().getId().equals(student.getId())) {
                studentGrades.add(g);
            }
        }
        return studentGrades;
    }

    // Print transcript
    public void printTranscript(Student student) {
        List<Grade> studentGrades = getGrades(student);

        System.out.println("\n=== Transcript for " + student.getName() + " ===");

        if (studentGrades.isEmpty()) {
            System.out.println("No grades available.");
            return;
        }

        double totalPoints = 0;
        int totalCredits = 0;

        for (Grade g : studentGrades) {
            System.out.println(
                g.getCourse().getCourseCode() + " - " +
                g.getCourse().getCourseName() + ": " +
                g.getLetter()
            );

            totalPoints += convertLetterToGPA(g.getLetter()) *
                           g.getCourse().getCreditUnits();
            totalCredits += g.getCourse().getCreditUnits();
        }

        double gpa = totalCredits == 0 ? 0 : totalPoints / totalCredits;
        System.out.println("Total Credits: " + totalCredits);
        System.out.println("GPA: " + String.format("%.2f", gpa));
    }

    // GPA conversion
    private double convertLetterToGPA(String letter) {
        switch (letter) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default:  return 0.0;
        }
    }
}
