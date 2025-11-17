package com.bankapp.banking_system.mapper;

import com.bankapp.banking_system.dto.request.RegisterRequest;
import com.bankapp.banking_system.dto.response.UserResponse;
import com.bankapp.banking_system.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(RegisterRequest dto);

    UserResponse toResponse(User entity);
}
