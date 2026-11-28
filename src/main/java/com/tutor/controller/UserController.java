
package com.tutor.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutor.model.User;
import com.tutor.service.UserService;

@RestController
@CrossOrigin(value = "*")
@RequestMapping(value = "/auth")
public class UserController {

    @Autowired
    private UserService service;

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {

        try {

            User savedUser = service.registerUser(user);

            Map<String, Object> response = new HashMap<>();

            response.put("message", "Registration Successful");
            response.put("user_id", savedUser.getUser_id());
            response.put("name", savedUser.getName());
            response.put("username", savedUser.getUsername());
            response.put("role", savedUser.getRole());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            Map<String, String> response = new HashMap<>();
            response.put("message", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestBody Map<String, String> loginData) {

        try {

            String loginId = loginData.get("loginId");
            String password = loginData.get("password");

            User loggedUser = service.loginUser(loginId, password);

            Map<String, Object> response = new HashMap<>();

            response.put("message", "Login Successful");
            response.put("user_id", loggedUser.getUser_id());
            response.put("name", loggedUser.getName());
            response.put("username", loggedUser.getUsername());
            response.put("role", loggedUser.getRole());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            Map<String, String> response = new HashMap<>();
            response.put("message", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }
    }

    // Forgot Password
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody Map<String, String> data) {

        try {

            String phonenumber = data.get("phonenumber");
            String newPassword = data.get("newPassword");

            service.resetPassword(phonenumber, newPassword);

            Map<String, String> response = new HashMap<>();

            response.put("message", "Password Reset Successful");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            Map<String, String> response = new HashMap<>();
            response.put("message", e.getMessage());

            return ResponseEntity
                    .badRequest()
                    .body(response);
        }
    }
}
