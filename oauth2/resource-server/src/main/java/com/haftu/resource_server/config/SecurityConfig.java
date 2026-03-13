package com.haftu.resource_server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth

                        // ✅ PUBLIC ENDPOINTS
                        .requestMatchers(HttpMethod.GET, "/api/products/**")
                        .permitAll()

                        // 🔒 PROTECTED ENDPOINTS
                        .requestMatchers(HttpMethod.POST, "/api/products/**")
                        .hasAuthority("SCOPE_product.write")

                        .requestMatchers(HttpMethod.PUT, "/api/products/**")
                        .hasAuthority("SCOPE_product.write")

                        .requestMatchers(HttpMethod.DELETE, "/api/products/**")
                        .hasAuthority("SCOPE_product.write")

                        .anyRequest().authenticated()
                )

                // OAuth2 JWT validation
                .oauth2ResourceServer(oauth -> oauth
                        .jwt(Customizer.withDefaults())
                );


        return http.build();
    }
}
