package com.uni.verse.controller;


import com.uni.verse.entity.User;
import com.uni.verse.jwt.JwtUtil;
import com.uni.verse.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> req) {

        String email = req.get("email").trim().toLowerCase();
        String rawPassword = req.get("password").trim();

        String encodedPassword = passwordEncoder.encode(rawPassword);

        userRepository.save(new User(email, encodedPassword));
        return "User registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> req) {

        String email = req.get("email").trim().toLowerCase();
        String rawPassword = req.get("password").trim();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

}

