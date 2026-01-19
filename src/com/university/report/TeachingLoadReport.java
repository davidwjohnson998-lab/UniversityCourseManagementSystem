package com.university.report;

import com.university.usermanagement.Instructor;
import com.university.course.Course;
import java.util.List;

public class TeachingLoadReport extends Report {

    private Instructor instructor;
    private List<Course> assignedCourses;

    public TeachingLoadReport(Instructor instructor, List<Course> assignedCourses) {
        super("Teaching Load for " + instructor.getName());
        this.instructor = instructor;
        this.assignedCourses = assignedCourses;
    }

    @Override
    public void generate() {
        System.out.println("=== " + title + " ===");
        for (Course course : assignedCourses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
        System.out.println("Total Courses: " + assignedCourses.size());
    }
}
