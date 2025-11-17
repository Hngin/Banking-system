package com.bankapp.banking_system.mapper;

import com.bankapp.banking_system.dto.response.TransactionResponse;
import com.bankapp.banking_system.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    TransactionResponse toResponse(Transaction entity);
}
