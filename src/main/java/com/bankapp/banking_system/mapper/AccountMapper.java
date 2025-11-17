package com.bankapp.banking_system.mapper;

import com.bankapp.banking_system.dto.request.CreateAccountRequest;
import com.bankapp.banking_system.dto.response.AccountResponse;
import com.bankapp.banking_system.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    Account toEntity(CreateAccountRequest dto);

    @Mapping(source = "user.username", target = "username")
    AccountResponse toResponse(Account entity);
}