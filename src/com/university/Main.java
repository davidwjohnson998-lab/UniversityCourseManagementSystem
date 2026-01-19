package com.university;

import com.university.usermanagement.*;
import com.university.auth.*;
import com.university.course.*;
import com.university.enrollment.*;
import com.university.grade.*;
import com.university.notification.*;
import com.university.report.*;
import com.university.persistence.*;
import com.university.exception.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // ====== Sample Users ======
        List<User> users = new ArrayList<>();
        Student s1 = new Student("S001", "Alice", "alice@example.com", "alice", "123");
        Student s2 = new Student("S002", "Bob", "bob@example.com", "bob123", "123");
        Instructor i1 = new Instructor("I001", "Dr. Charles", "charles@example.com", "charles", "123");
        Admin a1 = new Admin("A001", "Admin John", "admin@example.com", "admin", "123");

        users.add(s1);
        users.add(s2);
        users.add(i1);
        users.add(a1);

        // ====== Courses ======
        Course c1 = new Course("CS101", "Intro to CS", 3, 30);
        Course c2 = new Course("CS102", "Data Structures", 3, 25);

        // ====== Authentication ======
        AuthService authService = new AuthService(users);

        System.out.println("=== LOGIN AS STUDENT ===");
        try {
            User loggedStudent = authService.login("alice", "123");
            System.out.println("Logged in as: " + loggedStudent.getName());
            loggedStudent.displayMenu();
        } catch (AuthenticationException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        System.out.println("\n=== LOGIN AS INSTRUCTOR ===");
        try {
            User loggedInstructor = authService.login("charles", "123");
            System.out.println("Logged in as: " + loggedInstructor.getName());
            loggedInstructor.displayMenu();
        } catch (AuthenticationException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        System.out.println("\n=== LOGIN AS ADMIN ===");
        try {
            User loggedAdmin = authService.login("admin", "123");
            System.out.println("Logged in as: " + loggedAdmin.getName());
            loggedAdmin.displayMenu();
        } catch (AuthenticationException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        // ====== Enrollment Service Test ======
        EnrollmentService enrollmentService = new EnrollmentService();
        System.out.println("\n--- Testing Enrollment ---");
        boolean e1 = enrollmentService.enroll(s1, c1);
        boolean e2 = enrollmentService.enroll(s1, c2);
        System.out.println("Enrollment CS101 success: " + e1);
        System.out.println("Enrollment CS102 success: " + e2);
        System.out.println("Alice total credits: " + s1.getTotalCredits());

        // ====== Grade Service Test ======
        GradeService gradeService = new GradeService();
        System.out.println("\n--- Assigning Grades ---");
        gradeService.assignGrade(s1, c1, 92);  // A
        gradeService.assignGrade(s1, c2, 85);  // B

        // ====== Print Transcript ======
        System.out.println("\n--- Alice's Transcript ---");
        gradeService.printTranscript(s1);

        // ====== Notification Service Test ======
        NotificationService notificationService = new NotificationService();

        System.out.println("\n--- Sending Notifications ---");
        notificationService.sendNotification(s1, "You have been enrolled in CS101.");
        notificationService.sendNotification(s1, "Your grade for CS101 has been released.");

        System.out.println("\n--- Viewing Notifications ---");
        notificationService.viewNotifications(s1);

        // ====== System Test End ======
        System.out.println("\n=== SYSTEM TEST COMPLETE ===");
    }
}
