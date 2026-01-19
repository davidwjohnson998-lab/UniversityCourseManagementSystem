package com.university.usermanagement;

import java.io.Serializable;

public abstract class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String email;
    private String username;
    private String password;
    private Role role;

    // No-arg constructor for serialization or frameworks
    protected User() {}

    // Main constructor
    public User(String id, String name, String email,
                String username, String password, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // ===== Getters =====
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    // ===== Setters =====
    public void setId(String id) {
        if (id != null && !id.isEmpty()) this.id = id;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) this.name = name;
    }

    public void setEmail(String email) {
        if (email != null && !email.isEmpty()) this.email = email;
    }

    public void setUsername(String username) {
        if (username != null && !username.isEmpty()) this.username = username;
    }

    public void setPassword(String password) {
        if (password != null && !password.isEmpty()) this.password = password;
    }

    public void setRole(Role role) {
        if (role != null) this.role = role;
    }

    // ===== Abstract method =====
    public abstract void displayMenu();
}
