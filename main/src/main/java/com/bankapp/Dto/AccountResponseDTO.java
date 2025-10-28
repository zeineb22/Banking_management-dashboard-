package com.bankapp.Dto;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class AccountResponseDTO {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private String accountType;
    private String clientName;
    private LocalDateTime createdAt;
    // Constructor with all fields
    public AccountResponseDTO(Long id, String accountNumber, BigDecimal balance, String accountType, String clientName, LocalDateTime createdAt) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.clientName = clientName;
        this.createdAt = createdAt;
    }

}
