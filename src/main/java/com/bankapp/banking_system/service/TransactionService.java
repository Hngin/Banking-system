package com.bankapp.banking_system.service;

import com.bankapp.banking_system.dto.request.DepositRequest;
import com.bankapp.banking_system.dto.request.WithdrawRequest;
import com.bankapp.banking_system.dto.request.TransferRequest;
import com.bankapp.banking_system.dto.response.TransactionResponse;

import java.util.List;

public interface TransactionService {
    TransactionResponse deposit(DepositRequest request, String performedBy);
    TransactionResponse withdraw(WithdrawRequest request, String performedBy);
    TransactionResponse transfer(TransferRequest request, String performedBy);
    List<TransactionResponse> getHistory(String accountNumber);
}
