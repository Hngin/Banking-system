package com.bankapp.banking_system.service;

import com.bankapp.banking_system.dto.request.CreateAccountRequest;
import com.bankapp.banking_system.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(String username, CreateAccountRequest request);
    AccountResponse getByAccountNumber(String accountNumber);
    List<AccountResponse> getAccountsForUser(String username);
}
