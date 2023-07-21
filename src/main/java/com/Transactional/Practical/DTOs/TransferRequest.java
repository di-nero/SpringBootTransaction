package com.Transactional.Practical.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransferRequest {
    @NotNull(message = "toAccountId cannot be empty")
    private Long toAccountId;

    @NotNull(message = "fromAccountId cannot be empty")
    private Long fromAccountId;

    @NotNull(message = "Amount cannot be empty")
    @Positive(message = "amount must be positive")
    private double amount;

}
