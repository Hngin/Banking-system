package com.bankapp.banking_system.controller;

import com.bankapp.banking_system.dto.request.LoginRequest;
import com.bankapp.banking_system.dto.request.RegisterRequest;
import com.bankapp.banking_system.dto.response.AuthResponse;
import com.bankapp.banking_system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Validated @RequestBody RegisterRequest req) {
        authService.register(req);
        return ResponseEntity.ok().body("registered");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Validated @RequestBody LoginRequest req) {
        AuthResponse res = authService.login(req);
        return ResponseEntity.ok(res);
    }
}
