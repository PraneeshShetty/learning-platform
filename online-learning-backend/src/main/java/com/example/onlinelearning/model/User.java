package com.example.onlinelearning.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import java.time.LocalDateTime;

@Document(collection = "users")
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String email;

    private String fullName;
    private String password;
    private UserRole role;  // STUDENT, PROVIDER, ADMIN
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean active;
    
    // Provider-specific fields
    private String organization;
    private String bio;

    // Enrollment tracking
    private java.util.List<String> enrolledCourseIds;

    public enum UserRole {
        STUDENT, PROVIDER, ADMIN
    }

    public User() {
        this.enrolledCourseIds = new java.util.ArrayList<>();
        this.active = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public User(String email, String fullName, String password, UserRole role) {
        this();
        this.email = email;
        this.fullName = fullName;
        this.password = password;
        this.role = role;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public java.util.List<String> getEnrolledCourseIds() { return enrolledCourseIds; }
    public void setEnrolledCourseIds(java.util.List<String> enrolledCourseIds) { this.enrolledCourseIds = enrolledCourseIds; }

    public void enrollCourse(String courseId) {
        if (!this.enrolledCourseIds.contains(courseId)) {
            this.enrolledCourseIds.add(courseId);
        }
    }

    public void unenrollCourse(String courseId) {
        this.enrolledCourseIds.remove(courseId);
    }
}
