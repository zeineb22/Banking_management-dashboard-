package com.bankapp.service;

import com.bankapp.model.Account;
import com.bankapp.model.Transaction;
import com.bankapp.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;

    @Transactional
    public Transaction createDeposit(Long accountId, BigDecimal amount, String description) {
        Account account = accountService.getAccountById(accountId);
        account.setBalance(account.getBalance().add(amount));

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");
        transaction.setDescription(description);

        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction createWithdrawal(Long accountId, BigDecimal amount, String description) {
        Account account = accountService.getAccountById(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        account.setBalance(account.getBalance().subtract(amount));

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("WITHDRAWAL");
        transaction.setDescription(description);

        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction createTransfer(Long fromAccountId, Long toAccountId, BigDecimal amount, String description) {
        createWithdrawal(fromAccountId, amount, "Transfer to account " + toAccountId);
        return createDeposit(toAccountId, amount, "Transfer from account " + fromAccountId);
    }

    public List<Transaction> getTransactionsByAccount(Long accountId) {
        return transactionRepository.findByAccountIdOrderByTransactionDateDesc(accountId);
    }
}