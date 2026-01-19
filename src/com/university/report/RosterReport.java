package com.university.report;

import com.university.course.Course;
import com.university.enrollment.Enrollment;
import java.util.List;

public class RosterReport extends Report {

    private Course course;
    private List<Enrollment> enrollments;

    public RosterReport(Course course, List<Enrollment> enrollments) {
        super("Roster for " + course.getCourseCode());
        this.course = course;
        this.enrollments = enrollments;
    }

    @Override
    public void generate() {
        System.out.println("=== " + title + " ===");
        for (Enrollment e : enrollments) {
            if (e.getCourse().getCourseCode().equals(course.getCourseCode()) &&
                e.getStatus().equals("ENROLLED")) {
                System.out.println(e.getStudent().getName() + " (ID: " +
                                   e.getStudent().getId() + ")");
            }
        }
        System.out.println("Total Enrolled: " + course.getEnrolledCount());
    }
}
