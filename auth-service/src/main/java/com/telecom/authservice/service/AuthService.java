package com.telecom.authservice.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.telecom.authservice.dto.AuthResponse;
import com.telecom.authservice.dto.LoginRequest;
import com.telecom.authservice.dto.RegisterRequest;
import com.telecom.authservice.entity.Role;
import com.telecom.authservice.entity.User;
import com.telecom.authservice.exception.BadRequestException;
import com.telecom.authservice.exception.UnauthorizedException;
import com.telecom.authservice.repository.UserRepository;
import com.telecom.authservice.security.JwtService;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

  public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
  }

  public AuthResponse register(RegisterRequest req) {
    if (userRepository.existsByEmail(req.getEmail())) {
      throw new BadRequestException("Email already exists");
    }

    Role role;
    try {
      role = Role.valueOf(req.getRole().toUpperCase());
    } catch (Exception e) {
      throw new BadRequestException("Invalid role. Use CUSTOMER / ADMIN / SUPPORT");
    }

    User user = new User(
        req.getName(),
        req.getEmail(),
        passwordEncoder.encode(req.getPassword()),
        role
    );

    User saved = userRepository.save(user);

    String token = jwtService.generateToken(saved.getId(), saved.getEmail(), saved.getRole().name());
    return new AuthResponse(token, saved.getRole().name(), saved.getId(), saved.getEmail(), saved.getName());
  }

  public AuthResponse login(LoginRequest req) {
    User user = userRepository.findByEmail(req.getEmail())
        .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

    if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
      throw new UnauthorizedException("Invalid email or password");
    }

    String token = jwtService.generateToken(user.getId(), user.getEmail(), user.getRole().name());
    return new AuthResponse(token, user.getRole().name(), user.getId(), user.getEmail(), user.getName());
  }
}

