package com.bankapp.banking_system.controller;

import com.bankapp.banking_system.dto.request.DepositRequest;
import com.bankapp.banking_system.dto.request.WithdrawRequest;
import com.bankapp.banking_system.dto.request.TransferRequest;
import com.bankapp.banking_system.dto.response.TransactionResponse;
import com.bankapp.banking_system.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponse> deposit(@AuthenticationPrincipal UserDetails userDetails,
                                                       @Validated @RequestBody DepositRequest req) {
        return ResponseEntity.ok(transactionService.deposit(req, userDetails.getUsername()));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponse> withdraw(@AuthenticationPrincipal UserDetails userDetails,
                                                        @Validated @RequestBody WithdrawRequest req) {
        return ResponseEntity.ok(transactionService.withdraw(req, userDetails.getUsername()));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(@AuthenticationPrincipal UserDetails userDetails,
                                                        @Validated @RequestBody TransferRequest req) {
        return ResponseEntity.ok(transactionService.transfer(req, userDetails.getUsername()));
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> history(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transactionService.getHistory(accountNumber));
    }
}
