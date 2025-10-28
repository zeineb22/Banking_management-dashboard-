package com.bankapp.Dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class CardUpdateDTO {
    private String cardType; // permet de mettre à jour le type de carte
    private boolean active;  // pour activer/désactiver une carte
    private LocalDate expiryDate; // permet de mettre à jour la date d'expiration
}
