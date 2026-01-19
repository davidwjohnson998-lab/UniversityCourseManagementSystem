package com.university.course;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    private String courseCode;
    private String courseName;
    private int creditUnits;
    private int capacity;
    private List<Course> prerequisites;
    private List<String> enrolledStudentIds;

    public Course(String courseCode, String courseName,
                  int creditUnits, int capacity) {

        this.courseCode = courseCode;
        this.courseName = courseName;
        this.creditUnits = creditUnits;
        this.capacity = capacity;
        this.prerequisites = new ArrayList<>();
        this.enrolledStudentIds = new ArrayList<>();
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getCreditUnits() { return creditUnits; }
    public int getCapacity() { return capacity; }
    public List<Course> getPrerequisites() { return prerequisites; }
    public int getEnrolledCount() { return enrolledStudentIds.size(); }

    // Setters with validation
    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.isEmpty()) {
            this.courseName = courseName;
        }
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) this.capacity = capacity;
    }

    // Business logic
    public boolean isFull() {
        return enrolledStudentIds.size() >= capacity;
    }

    public void addPrerequisite(Course course) {
        prerequisites.add(course);
    }

    public boolean enrollStudent(String studentId) {
        if (!isFull() && !enrolledStudentIds.contains(studentId)) {
            enrolledStudentIds.add(studentId);
            return true;
        }
        return false;
    }

    public void dropStudent(String studentId) {
        enrolledStudentIds.remove(studentId);
    }
}
