package com.example.onlinelearning.dto;

import com.example.onlinelearning.model.User.UserRole;

public class SignupRequest {
    private String email;
    private String fullName;
    private String password;
    private UserRole role;  // STUDENT, PROVIDER, ADMIN
    private String organization;  // For providers

    public SignupRequest() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }
}
