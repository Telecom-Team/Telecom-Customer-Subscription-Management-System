package com.telecom.auth.dto;

import com.telecom.auth.entity.UserRole;

public class LoginResponse {
    private String token;
    private UserRole role;
    private Long userId;
    private String name;

    public LoginResponse(String token, UserRole role, Long userId, String name) {
        this.token = token;
        this.role = role;
        this.userId = userId;
        this.name = name;
    }

    public String getToken() { return token; }
    public UserRole getRole() { return role; }
    public Long getUserId() { return userId; }
    public String getName() { return name; }
}

