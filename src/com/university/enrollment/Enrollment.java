package com.university.enrollment;

import com.university.usermanagement.Student;
import com.university.course.Course;
import com.university.exception.EnrollmentException;

public class Enrollment {

    private Student student;
    private Course course;
    private String status; // "ENROLLED" or "DROPPED"

    public Enrollment(Student student, Course course) throws EnrollmentException {
        this.student = student;
        this.course = course;

        if (course.isFull()) {
            throw new EnrollmentException("Cannot enroll: course " + course.getCourseCode() + " is full.");
        }

        this.status = "ENROLLED";
        course.enrollStudent(student.getId());
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getStatus() {
        return status;
    }

    public void drop() {
        this.status = "DROPPED";
        course.dropStudent(student.getId());
    }
}
