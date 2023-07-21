package com.Transactional.Practical.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AccountDTO {


    @NotBlank(message = "customer name cannot be empty")
    private String ownerName;

    @NotNull(message = "balance cannot be empty")
    @Positive(message = "balance must be positive")
    private double balance;

}
