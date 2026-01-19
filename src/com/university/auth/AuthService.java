package com.university.auth;

import java.util.List;
import com.university.usermanagement.User;
import com.university.exception.AuthenticationException;

public class AuthService {

    private List<User> users;

    public AuthService(List<User> users) {
        this.users = users;
    }

    public User login(String username, String password) throws AuthenticationException {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new AuthenticationException("Invalid username or password.");
    }
}
