package com.example.onlinelearning.service;

import com.example.onlinelearning.model.Course;
import com.example.onlinelearning.model.CourseRequest;
import com.example.onlinelearning.model.User;
import com.example.onlinelearning.repository.CourseRepository;
import com.example.onlinelearning.repository.CourseRequestRepository;
import com.example.onlinelearning.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    @Autowired
    private CourseRequestRepository courseRequestRepository;

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void initializeCourses() {
        if (repo.count() == 0) {
            // Create admin user for default courses
            User adminUser = new User("admin@onlinelearning.com", "Admin User", "admin123", User.UserRole.ADMIN);
            adminUser = userRepository.save(adminUser);

            addCourse(new Course("Java Programming", "Learn Java from basics to advanced concepts", adminUser.getId(), adminUser.getFullName()));
            addCourse(new Course("Web Development", "Master HTML, CSS, and JavaScript for web development", adminUser.getId(), adminUser.getFullName()));
            addCourse(new Course("Python for Data Science", "Learn Python programming with a focus on data science libraries", adminUser.getId(), adminUser.getFullName()));
            addCourse(new Course("Cloud Computing with AWS", "Deploy and manage applications on Amazon Web Services", adminUser.getId(), adminUser.getFullName()));
            addCourse(new Course("Machine Learning Basics", "Introduction to machine learning algorithms and applications", adminUser.getId(), adminUser.getFullName()));
        }
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Optional<Course> getCourseById(String id) {
        return repo.findById(id);
    }

    public Course addCourse(Course course) {
        return repo.save(course);
    }

    public Course updateCourse(String id, Course courseDetails) {
        Optional<Course> course = repo.findById(id);
        if (course.isPresent()) {
            Course existingCourse = course.get();
            existingCourse.setTitle(courseDetails.getTitle());
            existingCourse.setDescription(courseDetails.getDescription());
            existingCourse.setUpdatedAt(LocalDateTime.now());
            return repo.save(existingCourse);
        }
        return null;
    }

    public void deleteCourse(String id) {
        repo.deleteById(id);
    }

    // Course Request Methods for Provider Workflow
    public CourseRequest submitCourseRequest(String providerId, String providerName, String title, String description) {
        CourseRequest request = new CourseRequest(title, description, providerId, providerName);
        return courseRequestRepository.save(request);
    }

    public List<CourseRequest> getPendingCourseRequests() {
        return courseRequestRepository.findByStatus(CourseRequest.ApprovalStatus.PENDING);
    }

    public List<CourseRequest> getProviderCourseRequests(String providerId) {
        return courseRequestRepository.findByProviderId(providerId);
    }

    public CourseRequest approveCourseRequest(String requestId, String adminId) {
        Optional<CourseRequest> requestOpt = courseRequestRepository.findById(requestId);
        if (!requestOpt.isPresent()) {
            return null;
        }

        CourseRequest courseRequest = requestOpt.get();
        
        // Create the actual course
        Course newCourse = new Course(
                courseRequest.getTitle(),
                courseRequest.getDescription(),
                courseRequest.getProviderId(),
                courseRequest.getProviderName()
        );
        Course savedCourse = repo.save(newCourse);

        // Update the request
        courseRequest.setStatus(CourseRequest.ApprovalStatus.APPROVED);
        courseRequest.setReviewedAt(LocalDateTime.now());
        courseRequest.setReviewedBy(adminId);
        courseRequest.setCourseId(savedCourse.getId());
        
        return courseRequestRepository.save(courseRequest);
    }

    public CourseRequest rejectCourseRequest(String requestId, String adminId, String rejectionReason) {
        Optional<CourseRequest> requestOpt = courseRequestRepository.findById(requestId);
        if (!requestOpt.isPresent()) {
            return null;
        }

        CourseRequest courseRequest = requestOpt.get();
        courseRequest.setStatus(CourseRequest.ApprovalStatus.REJECTED);
        courseRequest.setReviewedAt(LocalDateTime.now());
        courseRequest.setReviewedBy(adminId);
        courseRequest.setRejectionReason(rejectionReason);

        return courseRequestRepository.save(courseRequest);
    }

    // Student enrollment
    public boolean enrollStudent(String studentId, String courseId) {
        Optional<Course> courseOpt = repo.findById(courseId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.enrollStudent(studentId);
            repo.save(course);

            // Update user's enrolled courses
            Optional<User> userOpt = userRepository.findById(studentId);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                user.enrollCourse(courseId);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }

    public boolean unenrollStudent(String studentId, String courseId) {
        Optional<Course> courseOpt = repo.findById(courseId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.unenrollStudent(studentId);
            repo.save(course);

            // Update user's enrolled courses
            Optional<User> userOpt = userRepository.findById(studentId);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                user.unenrollCourse(courseId);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }

    public List<Course> getStudentCourses(String studentId) {
        Optional<User> userOpt = userRepository.findById(studentId);
        if (userOpt.isPresent()) {
            return repo.findAllById(userOpt.get().getEnrolledCourseIds());
        }
        return List.of();
    }
}