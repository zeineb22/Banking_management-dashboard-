package com.bankapp.Dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class AccountUpdateDTO {
    private BigDecimal balance;
    private String accountType;
}
