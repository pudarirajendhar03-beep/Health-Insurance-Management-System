
package com.healthinsurance.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.healthinsurance.entity.User;
import com.healthinsurance.enums.UserRole;
import com.healthinsurance.repository.UserRepository;
import com.healthinsurance.service.PasswordService;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createTestUser(
            UserRepository repo,
            PasswordService passwordService) {

        return args -> {

            if (!repo.existsByEmail("anil@test.com")) {

                User user = new User();

                user.setEmail("anil@test.com");
                user.setPassword(
                    passwordService.encodePassword("Test@123")
                );
                user.setRole(UserRole.MEMBER);
                user.setActive(true);

                repo.save(user);

                System.out.println("Test user created!");
            }
        };
    }
}
