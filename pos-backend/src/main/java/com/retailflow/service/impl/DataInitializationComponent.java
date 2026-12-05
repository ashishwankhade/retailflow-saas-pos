package com.retailflow.service.impl;

import com.retailflow.domain.UserRole;
import com.retailflow.modal.User;
import com.retailflow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializationComponent implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    @Value("${RETAILFLOW_ADMIN_EMAIL:}")
    private String adminUsername;

    @Value("${RETAILFLOW_ADMIN_PASSWORD:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (!adminUsername.isBlank() && !adminPassword.isBlank()) {
            initializeAdminUser();
        }
    }

    private void initializeAdminUser() {

        if (userRepository.findByEmail(adminUsername)==null) {
            User adminUser = new User();

            adminUser.setPassword(passwordEncoder.encode(adminPassword));
            adminUser.setFullName("RetailFlow Admin");
            adminUser.setEmail(adminUsername);
            adminUser.setRole(UserRole.ROLE_ADMIN);

            User admin=userRepository.save(adminUser);
        }
    }
}
