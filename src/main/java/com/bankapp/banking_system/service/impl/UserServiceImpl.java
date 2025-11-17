package com.bankapp.banking_system.service.impl;

import com.bankapp.banking_system.dto.response.UserResponse;
import com.bankapp.banking_system.entity.User;
import com.bankapp.banking_system.exception.ResourceNotFoundException; // THÊM IMPORT
import com.bankapp.banking_system.mapper.UserMapper;
import com.bankapp.banking_system.repository.UserRepository;
import com.bankapp.banking_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse getByUsername(String username) {
        // Đã sửa lỗi RuntimeException thành ResourceNotFoundException
        User u = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return userMapper.toResponse(u);
    }
}