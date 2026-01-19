package com.university.usermanagement;

import java.util.List;
import java.util.Iterator;
import com.university.exception.AuthenticationException;

public class AdminService {

    private List<User> users;

    public AdminService(List<User> users) {
        this.users = users;
    }

    // Add a new user
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName() + " (" + user.getRole() + ")");
    }

    // Remove a user by ID
    public void removeUser(String userId) {
        Iterator<User> it = users.iterator();
        while (it.hasNext()) {
            User user = it.next();
            if (user.getId().equals(userId)) {
                it.remove();
                System.out.println("User removed: " + user.getName());
                return;
            }
        }
        System.out.println("User with ID " + userId + " not found.");
    }

    // Update user information
    public void updateUser(String userId, String name, String email, String username, String password) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                if (name != null) user.setName(name);
                if (email != null) user.setEmail(email);
                if (username != null) user.setUsername(username);
                if (password != null) user.setPassword(password);
                System.out.println("User updated: " + user.getName());
                return;
            }
        }
        System.out.println("User with ID " + userId + " not found.");
    }

    // List all users
    public void listUsers() {
        System.out.println("=== List of Users ===");
        for (User user : users) {
            System.out.println(user.getId() + " - " + user.getName() + " (" + user.getRole() + ")");
        }
    }

    // Find a user by username
    public User findUserByUsername(String username) throws AuthenticationException {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        throw new AuthenticationException("User not found: " + username);
    }
}
