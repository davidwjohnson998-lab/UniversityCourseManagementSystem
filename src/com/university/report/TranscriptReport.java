package com.university.report;

import com.university.usermanagement.Student;
import com.university.enrollment.Enrollment;
import java.util.List;

public class TranscriptReport extends Report {

    private Student student;
    private List<Enrollment> enrollments;

    public TranscriptReport(Student student, List<Enrollment> enrollments) {
        super("Transcript for " + student.getName());
        this.student = student;
        this.enrollments = enrollments;
    }

    @Override
    public void generate() {
        System.out.println("=== " + title + " ===");
        for (Enrollment e : enrollments) {
            if (e.getStudent().getId().equals(student.getId()) &&
                e.getStatus().equals("ENROLLED")) {
                System.out.println(e.getCourse().getCourseCode() + " - " +
                                   e.getCourse().getCourseName());
            }
        }
        System.out.println("Total Credits: " + student.getTotalCredits());
    }
}
