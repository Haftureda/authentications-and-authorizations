package com.haftu.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;

import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(exchange -> exchange

                        // PUBLIC ENDPOINTS
                        .pathMatchers(HttpMethod.GET, "/api/products/**").permitAll()

                        .pathMatchers("/actuator/health").permitAll()

                        // PROTECTED ENDPOINTS
                        .anyExchange().authenticated()
                )

                // JWT validation
                .oauth2ResourceServer(oauth -> oauth
                       .jwt(Customizer.withDefaults())
                )

                .build();
    }
}