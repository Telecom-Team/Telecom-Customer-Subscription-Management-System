package com.telecom.auth.service.impl;

import com.telecom.auth.dto.LoginRequest;
import com.telecom.auth.dto.LoginResponse;
import com.telecom.auth.dto.RegisterRequest;
import com.telecom.auth.entity.User;
import com.telecom.auth.entity.UserRole;
import com.telecom.auth.repository.UserRepository;
import com.telecom.auth.security.JwtUtil;
import com.telecom.auth.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository repo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public String registerCustomer(RegisterRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setMobile(req.getMobile());
        user.setAddress(req.getAddress());
        user.setRole(UserRole.CUSTOMER);

        repo.save(user);
        return "Customer registered successfully";
    }

    @Override
    public LoginResponse login(LoginRequest req) {
        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        // IMPORTANT: role must match DB role
        if (user.getRole() != req.getRole()) {
            throw new IllegalArgumentException("Invalid role for this account");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole());
        return new LoginResponse(token, user.getRole(), user.getId(), user.getName());
    }
}
