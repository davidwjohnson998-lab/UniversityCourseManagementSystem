package com.university.usermanagement;

import java.io.Serializable;

public class Admin extends User implements Serializable {

    private static final long serialVersionUID = 1L;

    public Admin(String id, String name, String email,
                 String username, String password) {

        super(id, name, email, username, password, Role.ADMIN);
    }

    @Override
    public void displayMenu() {
        System.out.println("===== Admin Menu =====");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Courses");
        System.out.println("3. View Reports");
        System.out.println("4. Send Announcements");
        System.out.println("0. Logout");
    }
}
