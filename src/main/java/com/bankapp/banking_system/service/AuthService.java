package com.bankapp.banking_system.service;

import com.bankapp.banking_system.dto.request.RegisterRequest;
import com.bankapp.banking_system.dto.request.LoginRequest;
import com.bankapp.banking_system.dto.response.AuthResponse;

public interface AuthService {
    void register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
