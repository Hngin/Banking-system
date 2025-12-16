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

import java.math.BigDecimal;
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
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản"));
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new InvalidTransactionException("Tài khoản chưa kích họat");
        }
        acc.setBalance(acc.getBalance().add(request.getAmount()));
        accountRepository.save(acc);

        Transaction t = Transaction.builder()
                .type("DEPOSIT")
                .amount(request.getAmount())
                .description("Gửi tiền bởi " + performedBy)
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
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản"));
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new InvalidTransactionException("Tài khoản chưa kích họat");
        }
        if (acc.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InvalidTransactionException("số dư không đủ");
        }
        acc.setBalance(acc.getBalance().subtract(request.getAmount()));
        accountRepository.save(acc);

        Transaction t = Transaction.builder()
                .type("WITHDRAW")
                .amount(request.getAmount())
                .description("Rút tiền bởi " + performedBy)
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
            throw new InvalidTransactionException("Tài khoản nhận và tài khoản chuyển phải khác nhau");
        }
        Account from = accountRepository.findByAccountNumber(request.getFromAccount())
                .orElseThrow(() -> new ResourceNotFoundException("Không thấy tài khoản gửi"));
        Account to = accountRepository.findByAccountNumber(request.getToAccount())
                .orElseThrow(() -> new ResourceNotFoundException("Không thấy tài khoản nhận"));

        if (!"ACTIVE".equalsIgnoreCase(from.getStatus()) || !"ACTIVE".equalsIgnoreCase(to.getStatus())) {
            throw new InvalidTransactionException("Một trong các tài khoản không hoạt động");
        }
        if (from.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InvalidTransactionException("Số dư trong tài khoản không đủ.");
        }

        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));
        accountRepository.save(from);
        accountRepository.save(to);

        Transaction t = Transaction.builder()
                .type("TRANSFER")
                .amount(request.getAmount())
                .description("chuyển khoản bởi " + performedBy)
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