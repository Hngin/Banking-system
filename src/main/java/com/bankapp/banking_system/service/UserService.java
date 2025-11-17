package com.bankapp.banking_system.service;

import com.bankapp.banking_system.dto.response.UserResponse;

public interface UserService {
    UserResponse getByUsername(String username);
}
