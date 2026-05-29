package com.example.onlinelearning.controller;

import com.example.onlinelearning.dto.LoginRequest;
import com.example.onlinelearning.dto.SignupRequest;
import com.example.onlinelearning.dto.AuthResponse;
import com.example.onlinelearning.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        if (request.getEmail() == null || request.getEmail().trim().isEmpty() ||
            request.getPassword() == null || request.getPassword().trim().isEmpty() ||
            request.getFullName() == null || request.getFullName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new AuthResponse("All fields are required"));
        }

        AuthResponse response = authService.signup(request);
        
        // Check if signup was successful
        if (response.getToken() != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request.getEmail() == null || request.getEmail().trim().isEmpty() ||
            request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new AuthResponse("Email and password are required"));
        }

        AuthResponse response = authService.login(request);
        
        // Check if login was successful
        if (response.getToken() != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable String userId) {
        var userOpt = authService.getUserById(userId);
        
        if (userOpt.isPresent()) {
            var user = userOpt.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/profile/{userId}")
    public ResponseEntity<?> updateProfile(@PathVariable String userId, @RequestBody com.example.onlinelearning.model.User userDetails) {
        var userOpt = authService.getUserById(userId);
        
        if (userOpt.isPresent()) {
            var user = userOpt.get();
            if (userDetails.getFullName() != null) {
                user.setFullName(userDetails.getFullName());
            }
            if (userDetails.getBio() != null) {
                user.setBio(userDetails.getBio());
            }
            if (userDetails.getOrganization() != null) {
                user.setOrganization(userDetails.getOrganization());
            }
            var updatedUser = authService.updateUser(user);
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
