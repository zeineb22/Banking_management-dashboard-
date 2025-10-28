package com.bankapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "loans")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private BigDecimal interestRate;

    @Column(nullable = false)
    private Integer termMonths;

    private String status; // PENDING, APPROVED, REJECTED
    private LocalDateTime applicationDate;
    private LocalDateTime approvalDate;

    @PrePersist
    protected void onCreate() {
        applicationDate = LocalDateTime.now();
    }
}