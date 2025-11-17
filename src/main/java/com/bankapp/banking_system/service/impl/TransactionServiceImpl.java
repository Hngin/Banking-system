package com.bankapp.banking_system.service.impl;

import com.bankapp.banking_system.dto.request.DepositRequest;
import com.bankapp.banking_system.dto.request.TransferRequest;
import com.bankapp.banking_system.dto.request.WithdrawRequest;
import com.bankapp.banking_system.dto.response.TransactionResponse;
import com.bankapp.banking_system.entity.Account;
import com.bankapp.banking_system.entity.Transaction;
import com.bankapp.banking_system.exception.InvalidTransactionException;
import com.bankapp.banking_system.exception.ResourceNotFoundException;
import com.bankapp.banking_system.mapper.TransactionMapper;
import com.bankapp.banking_system.repository.AccountRepository;
import com.bankapp.banking_system.repository.TransactionRepository;
import com.bankapp.banking_system.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal; // THÊM IMPORT
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional
    public TransactionResponse deposit(DepositRequest request, String performedBy) {
        Account acc = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new InvalidTransactionException("Account not active");
        }
        // Sử dụng .add() an toàn
        acc.setBalance(acc.getBalance().add(request.getAmount()));
        accountRepository.save(acc);

        Transaction t = Transaction.builder()
                .type("DEPOSIT")
                .amount(request.getAmount())
                .description("Deposit by " + performedBy)
                .toAccount(acc.getAccountNumber())
                .fromAccount(null)
                .createdAt(LocalDateTime.now())
                .build();
        Transaction saved = transactionRepository.save(t);
        return transactionMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public TransactionResponse withdraw(WithdrawRequest request, String performedBy) {
        Account acc = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new InvalidTransactionException("Account not active");
        }
        // Sử dụng .compareTo() để so sánh BigDecimal
        if (acc.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InvalidTransactionException("Insufficient balance");
        }
        // Sử dụng .subtract() an toàn
        acc.setBalance(acc.getBalance().subtract(request.getAmount()));
        accountRepository.save(acc);

        Transaction t = Transaction.builder()
                .type("WITHDRAW")
                .amount(request.getAmount())
                .description("Withdraw by " + performedBy)
                .fromAccount(acc.getAccountNumber())
                .toAccount(null)
                .createdAt(LocalDateTime.now())
                .build();
        Transaction saved = transactionRepository.save(t);
        return transactionMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public TransactionResponse transfer(TransferRequest request, String performedBy) {
        if (request.getFromAccount().equals(request.getToAccount())) {
            throw new InvalidTransactionException("fromAccount and toAccount must be different");
        }
        Account from = accountRepository.findByAccountNumber(request.getFromAccount())
                .orElseThrow(() -> new ResourceNotFoundException("From account not found"));
        Account to = accountRepository.findByAccountNumber(request.getToAccount())
                .orElseThrow(() -> new ResourceNotFoundException("To account not found"));

        if (!"ACTIVE".equalsIgnoreCase(from.getStatus()) || !"ACTIVE".equalsIgnoreCase(to.getStatus())) {
            throw new InvalidTransactionException("One of accounts not active");
        }
        // Sử dụng .compareTo() để so sánh BigDecimal
        if (from.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InvalidTransactionException("Insufficient balance in from account");
        }

        // Sử dụng .subtract() và .add() an toàn
        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));
        accountRepository.save(from);
        accountRepository.save(to);

        Transaction t = Transaction.builder()
                .type("TRANSFER")
                .amount(request.getAmount())
                .description("Transfer by " + performedBy)
                .fromAccount(from.getAccountNumber())
                .toAccount(to.getAccountNumber())
                .createdAt(LocalDateTime.now())
                .build();
        Transaction saved = transactionRepository.save(t);
        return transactionMapper.toResponse(saved);
    }

    @Override
    public List<TransactionResponse> getHistory(String accountNumber) {
        return transactionRepository.findByFromAccountOrToAccountOrderByCreatedAtDesc(accountNumber, accountNumber)
                .stream()
                .map(transactionMapper::toResponse)
                .collect(Collectors.toList());
    }
}