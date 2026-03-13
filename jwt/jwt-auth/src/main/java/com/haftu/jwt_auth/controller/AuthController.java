package com.haftu.jwt_auth.controller;

import com.haftu.jwt_auth.dto.LoginRequest;
import com.haftu.jwt_auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        if(!request.getUsername().equals("admin")
                || !request.getPassword().equals("admin123")) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(request.getUsername());
    }
}