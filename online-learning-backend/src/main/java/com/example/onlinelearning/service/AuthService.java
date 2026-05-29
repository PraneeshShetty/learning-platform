package com.example.onlinelearning.service;

import com.example.onlinelearning.dto.LoginRequest;
import com.example.onlinelearning.dto.SignupRequest;
import com.example.onlinelearning.dto.AuthResponse;
import com.example.onlinelearning.model.User;
import com.example.onlinelearning.model.User.UserRole;
import com.example.onlinelearning.repository.UserRepository;
import com.example.onlinelearning.security.JwtTokenProvider;
import com.example.onlinelearning.security.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public AuthResponse signup(SignupRequest request) {
        // Check if email already exists
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            return new AuthResponse("Email already registered");
        }

        // Create new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPassword(PasswordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : UserRole.STUDENT);
        user.setOrganization(request.getOrganization());
        user.setActive(true);

        // Save user
        User savedUser = userRepository.save(user);

        // Generate token
        String token = jwtTokenProvider.generateToken(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getRole().toString()
        );

        return new AuthResponse(token, savedUser.getId(), savedUser.getEmail(),
                savedUser.getRole().toString(), savedUser.getFullName());
    }

    public AuthResponse login(LoginRequest request) {
        // Find user by email
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (!userOptional.isPresent()) {
            return new AuthResponse("Email not found");
        }

        User user = userOptional.get();

        // Check password
        if (!PasswordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new AuthResponse("Invalid password");
        }

        if (!user.isActive()) {
            return new AuthResponse("User account is inactive");
        }

        // Generate token
        String token = jwtTokenProvider.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRole().toString()
        );

        return new AuthResponse(token, user.getId(), user.getEmail(),
                user.getRole().toString(), user.getFullName());
    }

    public Optional<User> getUserById(String userId) {
        return userRepository.findById(userId);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User updateUser(User user) {
        return userRepository.save(user);
    }
}
