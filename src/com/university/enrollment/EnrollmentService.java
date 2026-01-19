package com.university.enrollment;

import com.university.usermanagement.Student;
import com.university.course.Course;
import com.university.exception.EnrollmentException;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments;
    private int maxCredits = 18; // maximum allowed per student

    public EnrollmentService() {
        enrollments = new ArrayList<>();
    }

    public boolean enroll(Student student, Course course) {

        // Check course capacity
        if (course.isFull()) {
            System.out.println("Cannot enroll. Course is full.");
            return false;
        }

        // Check prerequisites
        for (Course prereq : course.getPrerequisites()) {
            boolean completed = false;
            for (Enrollment e : enrollments) {
                if (e.getStudent().getId().equals(student.getId()) &&
                        e.getCourse().getCourseCode().equals(prereq.getCourseCode()) &&
                        e.getStatus().equals("ENROLLED")) {
                    completed = true;
                    break;
                }
            }
            if (!completed) {
                System.out.println("Cannot enroll. Prerequisite " + prereq.getCourseCode() + " not completed.");
                return false;
            }
        }

        // Check credit limit
        if (student.getTotalCredits() + course.getCreditUnits() > maxCredits) {
            System.out.println("Cannot enroll. Credit limit exceeded.");
            return false;
        }

        // Enroll student
        if (course.enrollStudent(student.getId())) {
            student.addCredits(course.getCreditUnits());
            try {
                enrollments.add(new Enrollment(student, course));
                System.out.println("Enrollment successful.");
            } catch (EnrollmentException ex) {
                System.out.println("Enrollment failed: " + ex.getMessage());
                return false;
            }
            return true;
        } else {
            System.out.println("Enrollment failed.");
            return false;
        }
    }

    public void drop(Student student, Course course) {
        for (Enrollment e : enrollments) {
            if (e.getStudent().getId().equals(student.getId()) &&
                    e.getCourse().getCourseCode().equals(course.getCourseCode()) &&
                    e.getStatus().equals("ENROLLED")) {
                e.drop();
                student.addCredits(-course.getCreditUnits()); // reduce credits
                System.out.println("Course dropped successfully.");
                return;
            }
        }
        System.out.println("No enrollment found to drop.");
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollments;
    }
}
