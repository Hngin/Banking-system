package com.bankapp.banking_system.service.impl;

import com.bankapp.banking_system.dto.request.CreateAccountRequest;
import com.bankapp.banking_system.dto.response.AccountResponse;
import com.bankapp.banking_system.entity.Account;
import com.bankapp.banking_system.entity.User;
import com.bankapp.banking_system.exception.ResourceNotFoundException;
import com.bankapp.banking_system.mapper.AccountMapper;
import com.bankapp.banking_system.repository.AccountRepository;
import com.bankapp.banking_system.repository.UserRepository;
import com.bankapp.banking_system.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal; // Import quan trọng
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    @Override
    @Transactional
    public AccountResponse createAccount(String username, CreateAccountRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Account acc = accountMapper.toEntity(request);

        // Sửa lỗi: Thay 0.0 (Double) bằng BigDecimal.ZERO
        if (acc.getBalance() == null) {
            acc.setBalance(BigDecimal.ZERO);
        }

        acc.setUser(user);
        if (acc.getStatus() == null) acc.setStatus("ACTIVE");

        Account saved = accountRepository.save(acc);
        return accountMapper.toResponse(saved);
    }

    @Override
    public AccountResponse getByAccountNumber(String accountNumber) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return accountMapper.toResponse(acc);
    }

    @Override
    public List<AccountResponse> getAccountsForUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return accountRepository.findByUser(user)
                .stream()
                .map(accountMapper::toResponse)
                .collect(Collectors.toList());
    }
}