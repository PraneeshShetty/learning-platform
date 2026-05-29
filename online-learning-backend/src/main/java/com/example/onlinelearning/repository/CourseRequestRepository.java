package com.example.onlinelearning.repository;

import com.example.onlinelearning.model.CourseRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRequestRepository extends MongoRepository<CourseRequest, String> {
    List<CourseRequest> findByStatus(CourseRequest.ApprovalStatus status);
    List<CourseRequest> findByProviderId(String providerId);
    List<CourseRequest> findByStatusAndProviderId(CourseRequest.ApprovalStatus status, String providerId);
}
