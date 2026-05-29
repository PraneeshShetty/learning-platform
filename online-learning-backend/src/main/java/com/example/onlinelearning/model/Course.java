package com.example.onlinelearning.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "courses")
public class Course {

    @Id
    private String id;

    private String title;
    private String description;
    private String providerId;  // The provider who created the course
    private String providerName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private java.util.List<String> enrolledStudentIds;

    public Course() {
        this.enrolledStudentIds = new java.util.ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Course(String title, String description) {
        this();
        this.title = title;
        this.description = description;
    }

    public Course(String title, String description, String providerId, String providerName) {
        this();
        this.title = title;
        this.description = description;
        this.providerId = providerId;
        this.providerName = providerName;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getProviderId() { return providerId; }
    public String getProviderName() { return providerName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public java.util.List<String> getEnrolledStudentIds() { return enrolledStudentIds; }

    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setProviderId(String providerId) { this.providerId = providerId; }
    public void setProviderName(String providerName) { this.providerName = providerName; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setEnrolledStudentIds(java.util.List<String> enrolledStudentIds) { this.enrolledStudentIds = enrolledStudentIds; }

    public void enrollStudent(String studentId) {
        if (!this.enrolledStudentIds.contains(studentId)) {
            this.enrolledStudentIds.add(studentId);
        }
    }

    public void unenrollStudent(String studentId) {
        this.enrolledStudentIds.remove(studentId);
    }
}