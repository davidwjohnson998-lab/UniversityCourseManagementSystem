package com.university.usermanagement;

import java.io.Serializable;

public class Student extends User implements Serializable {

    private static final long serialVersionUID = 1L; // recommended for Serializable

    private int totalCredits;

    public Student(String id, String name, String email,
                   String username, String password) {

        super(id, name, email, username, password, Role.STUDENT);
        this.totalCredits = 0;
    }

    public int getTotalCredits() {
        return totalCredits;
    }

    public void addCredits(int credits) {
        if (credits > 0) {
            this.totalCredits += credits;
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("===== Student Menu =====");
        System.out.println("1. Browse Courses");
        System.out.println("2. Enroll in Course");
        System.out.println("3. Drop Course");
        System.out.println("4. View Grades");
        System.out.println("5. View Transcript");
        System.out.println("0. Logout");
    }
}
