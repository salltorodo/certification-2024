package com.example.mototaxi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.mototaxi.model.UserAccount;
import com.example.mototaxi.repository.UserRepository;
import com.example.mototaxi.security.JwtUtil;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepo, BCryptPasswordEncoder encoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String role = body.getOrDefault("role", "ROLE_CLIENT");
        if (username == null || password == null) return ResponseEntity.badRequest().body("username & password required");
        if (userRepo.findByUsername(username).isPresent()) return ResponseEntity.badRequest().body("username exists");
        UserAccount u = new UserAccount();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRole(role);
        userRepo.save(u);
        return ResponseEntity.ok("registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        var userOpt = userRepo.findByUsername(username);
        if (userOpt.isEmpty()) return ResponseEntity.status(401).body("invalid credentials");
        UserAccount user = userOpt.get();
        if (!encoder.matches(password, user.getPassword())) return ResponseEntity.status(401).body("invalid credentials");
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
