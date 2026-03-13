package com.haftu.basic_auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

/*
Alternative option: use application.properties as

# Define a single default user
spring.security.user.name=admin
spring.security.user.password=admin123
spring.security.user.roles=ADMIN

But these are the limitations for application.properties
1. Single User Limit: Using application.properties only allows you to define one user.
   If you need multiple users (e.g., an admin and a user), you must stick with the Java
   @Bean configuration or a database.
2. No Password Encoder Needed: When defined in properties, Spring Boot automatically
   handles the password encoding for you (it effectively mimics the withDefaultPasswordEncoder() behavior).
3. Security Risk: Storing plain-text passwords in properties files is a major security risk for production.
   For a real environment, you should use environment variables or a secret manager:
 */

@Configuration
public class UserConfig {

    @Bean
    public UserDetailsService users() {

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin123")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}