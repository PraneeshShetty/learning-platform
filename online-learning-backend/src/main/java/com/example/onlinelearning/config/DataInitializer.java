package com.example.onlinelearning.config;

import com.example.onlinelearning.model.User;
import com.example.onlinelearning.model.User.UserRole;
import com.example.onlinelearning.repository.UserRepository;
import com.example.onlinelearning.security.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        String adminEmail = "admin@onlinelearning.com";
        if (!userRepository.findByEmail(adminEmail).isPresent()) {
            User admin = new User();
            admin.setEmail(adminEmail);
            admin.setFullName("Administrator");
            admin.setPassword(PasswordEncoder.encode("admin123"));
            admin.setRole(UserRole.ADMIN);
            admin.setActive(true);
            userRepository.save(admin);
            System.out.println("✓ Default admin user created: admin@onlinelearning.com / admin123");
        }
    }
}
