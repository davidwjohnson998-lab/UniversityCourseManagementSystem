package com.university.usermanagement;

import java.io.Serializable;

public class Instructor extends User implements Serializable {

    private static final long serialVersionUID = 1L; // recommended for Serializable

    public Instructor(String id, String name, String email,
                      String username, String password) {

        super(id, name, email, username, password, Role.INSTRUCTOR);
    }

    @Override
    public void displayMenu() {
        System.out.println("===== Instructor Menu =====");
        System.out.println("1. View Assigned Courses");
        System.out.println("2. View Course Roster");
        System.out.println("3. Assign Grades");
        System.out.println("4. Generate Teaching Load Report");
        System.out.println("0. Logout");
    }
}
