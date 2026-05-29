package com.example.onlinelearning.controller;

import com.example.onlinelearning.model.Course;
import com.example.onlinelearning.model.CourseRequest;
import com.example.onlinelearning.dto.CourseRequestDTO;
import com.example.onlinelearning.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*")
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @GetMapping
    public List<Course> getCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<?> getCourseById(@PathVariable String courseId) {
        Optional<Course> course = service.getCourseById(courseId);
        if (course.isPresent()) {
            return ResponseEntity.ok(course.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Course title is required");
        }
        Course savedCourse = service.addCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable String courseId, @RequestBody Course courseDetails) {
        Course updatedCourse = service.updateCourse(courseId, courseDetails);
        if (updatedCourse != null) {
            return ResponseEntity.ok(updatedCourse);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable String courseId) {
        service.deleteCourse(courseId);
        return ResponseEntity.noContent().build();
    }

    // ============= Course Request Endpoints (For Providers) =============

    @PostMapping("/request/submit")
    public ResponseEntity<?> submitCourseRequest(
            @RequestParam String providerId,
            @RequestParam String providerName,
            @RequestBody CourseRequestDTO request) {
        
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Course title is required");
        }

        CourseRequest courseRequest = service.submitCourseRequest(
                providerId,
                providerName,
                request.getTitle(),
                request.getDescription()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(courseRequest);
    }

    @GetMapping("/request/pending")
    public List<CourseRequest> getPendingRequests() {
        return service.getPendingCourseRequests();
    }

    @GetMapping("/request/provider/{providerId}")
    public List<CourseRequest> getProviderRequests(@PathVariable String providerId) {
        return service.getProviderCourseRequests(providerId);
    }

    @PutMapping("/request/{requestId}/approve")
    public ResponseEntity<?> approveCourseRequest(
            @PathVariable String requestId,
            @RequestParam String adminId) {
        
        CourseRequest approvedRequest = service.approveCourseRequest(requestId, adminId);
        if (approvedRequest != null) {
            return ResponseEntity.ok(approvedRequest);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/request/{requestId}/reject")
    public ResponseEntity<?> rejectCourseRequest(
            @PathVariable String requestId,
            @RequestParam String adminId,
            @RequestParam String reason) {
        
        CourseRequest rejectedRequest = service.rejectCourseRequest(requestId, adminId, reason);
        if (rejectedRequest != null) {
            return ResponseEntity.ok(rejectedRequest);
        }
        return ResponseEntity.notFound().build();
    }

    // ============= Student Enrollment Endpoints =============

    @PostMapping("/{courseId}/enroll")
    public ResponseEntity<?> enrollStudent(
            @PathVariable String courseId,
            @RequestParam String studentId) {
        
        boolean enrolled = service.enrollStudent(studentId, courseId);
        if (enrolled) {
            return ResponseEntity.ok("Student enrolled successfully");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{courseId}/unenroll")
    public ResponseEntity<?> unenrollStudent(
            @PathVariable String courseId,
            @RequestParam String studentId) {
        
        boolean unenrolled = service.unenrollStudent(studentId, courseId);
        if (unenrolled) {
            return ResponseEntity.ok("Student unenrolled successfully");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/student/{studentId}")
    public List<Course> getStudentCourses(@PathVariable String studentId) {
        return service.getStudentCourses(studentId);
    }
}