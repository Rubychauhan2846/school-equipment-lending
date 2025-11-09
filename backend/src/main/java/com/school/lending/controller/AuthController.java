package com.school.lending.controller;

import com.school.lending.model.User;
import com.school.lending.repository.UserRepository;
import com.school.lending.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password))
                .map(u -> {
                    String token = jwtUtil.generateToken(u.getId(), u.getUsername(), u.getRole());

                    // ✅ include user info in the response
                    return ResponseEntity.ok(Map.of(
                            "token", token,
                            "id", u.getId(),
                            "username", u.getUsername(),
                            "role", u.getRole().toString()
                    ));
                })
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }

}
