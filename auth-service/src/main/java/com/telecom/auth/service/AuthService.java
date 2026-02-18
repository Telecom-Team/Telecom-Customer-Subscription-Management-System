package com.telecom.auth.service;

import com.telecom.auth.dto.LoginRequest;
import com.telecom.auth.dto.LoginResponse;
import com.telecom.auth.dto.RegisterRequest;

public interface AuthService {
    String registerCustomer(RegisterRequest req);
    LoginResponse login(LoginRequest req);
}
