package com.bridgelabz.hms.service;

import com.bridgelabz.hms.dto.*;
import com.bridgelabz.hms.entity.*;
import com.bridgelabz.hms.repository.UserRepository;
import com.bridgelabz.hms.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public String register(AuthRequest req) {
        User user = new User(null, req.getName(), req.getEmail(),
                encoder.encode(req.getPassword()), Role.ADMIN);
        repo.save(user);
        return "User registered successfully";
    }

    public AuthResponse login(AuthRequest req) {
        User user = repo.findByEmail(req.getEmail()).orElseThrow();
        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token, "Login successful");
    }
}