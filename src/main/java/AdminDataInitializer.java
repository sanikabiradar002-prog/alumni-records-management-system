
package com.alumni_management;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    CommandLineRunner createAdmin(
            JdbcTemplate jdbc,
            PasswordEncoder encoder) {

        return args -> {
            Integer count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM admins WHERE username = ?",
                Integer.class,
                "admin"
            );

            if (count != null && count == 0) {

                String initialPassword =
                    System.getenv("ADMIN_INITIAL_PASSWORD");

                if (initialPassword == null ||
                    initialPassword.isBlank()) {
                    throw new IllegalStateException(
                        "ADMIN_INITIAL_PASSWORD is not configured."
                    );
                }

                jdbc.update(
                    "INSERT INTO admins (username, password_hash, role) VALUES (?, ?, ?)",
                    "admin",
                    encoder.encode(initialPassword),
                    "ADMIN"
                );

                System.out.println("Initial admin account created.");
            }
        };
    }
}
