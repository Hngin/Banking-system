package com.bankapp.banking_system.controller;

import com.bankapp.banking_system.dto.request.CreateAccountRequest;
import com.bankapp.banking_system.dto.response.AccountResponse;
import com.bankapp.banking_system.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> create(@AuthenticationPrincipal UserDetails userDetails,
                                                  @Validated @RequestBody CreateAccountRequest req) {
        AccountResponse res = accountService.createAccount(userDetails.getUsername(), req);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> get(@PathVariable String accountNumber) {
        return ResponseEntity.ok(accountService.getByAccountNumber(accountNumber));
    }

    @GetMapping("/me")
    public ResponseEntity<List<AccountResponse>> myAccounts(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(accountService.getAccountsForUser(userDetails.getUsername()));
    }
}
