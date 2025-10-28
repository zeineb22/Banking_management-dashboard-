package com.bankapp.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CardResponseDTO {
    private Long id;
    private String cardNumber;
    private String clientName;
    private String cardType;
    private LocalDate expiryDate;
    private boolean active;
    private LocalDateTime createdAt;
}