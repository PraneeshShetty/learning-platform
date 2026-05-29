package com.example.onlinelearning.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "course_requests")
public class CourseRequest {

    @Id
    private String id;
    
    private String title;
    private String description;
    private String providerId;
    private String providerName;
    private ApprovalStatus status;  // PENDING, APPROVED, REJECTED
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
    private String reviewedBy;  // Admin ID
    private String rejectionReason;
    private String courseId;  // If approved, reference to actual course

    public enum ApprovalStatus {
        PENDING, APPROVED, REJECTED
    }

    public CourseRequest() {
        this.status = ApprovalStatus.PENDING;
        this.submittedAt = LocalDateTime.now();
    }

    public CourseRequest(String title, String description, String providerId, String providerName) {
        this();
        this.title = title;
        this.description = description;
        this.providerId = providerId;
        this.providerName = providerName;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }

    public String getProviderName() { return providerName; }
    public void setProviderName(String providerName) { this.providerName = providerName; }

    public ApprovalStatus getStatus() { return status; }
    public void setStatus(ApprovalStatus status) { this.status = status; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(String reviewedBy) { this.reviewedBy = reviewedBy; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
}
