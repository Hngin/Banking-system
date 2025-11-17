package com.bankapp.banking_system.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreateAccountRequest {
    @NotBlank
    private String accountNumber;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true, message = "Số dư ban đầu không âmecho \"# Banking-system\" >> README.md ")
    private BigDecimal initialBalance;
}