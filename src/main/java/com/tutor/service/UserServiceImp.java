
package com.tutor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tutor.model.User;
import com.tutor.repository.UserRepository;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository repo;

    private BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    // Register User
    @Override
    public User registerUser(User user) {

        if (repo.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        if (repo.findByPhonenumber(user.getPhonenumber()).isPresent()) {
            throw new RuntimeException("Mobile number already exists");
        }

        user.setPassword(encoder.encode(user.getPassword()));

        user.setRole("USER");

        return repo.save(user);
    }

    // Login User
    @Override
    public User loginUser(String loginId, String password) {

        User user = repo.findByUsername(loginId)
                .or(() -> repo.findByPhonenumber(loginId))
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // Forgot Password
    @Override
    public void resetPassword(String phonenumber, String newPassword) {

        if (phonenumber == null || phonenumber.trim().isEmpty()) {
            throw new RuntimeException("Mobile number is required");
        }

        if (newPassword == null || newPassword.length() < 8) {
            throw new RuntimeException(
                    "Password must contain at least 8 characters");
        }

        User user = repo.findByPhonenumber(phonenumber.trim())
                .orElseThrow(() ->
                        new RuntimeException("Mobile number not registered"));

        user.setPassword(encoder.encode(newPassword));

        repo.save(user);
    }
}
