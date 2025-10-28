package com.bankapp.service;

import com.bankapp.Dto.AccountResponseDTO;
import com.bankapp.Dto.AccountUpdateDTO;
import com.bankapp.model.Account;
import com.bankapp.repository.AccountRepository;
import com.bankapp.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Transactional
    public void deposit(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
    }

    @Transactional
    public void withdraw(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account.getBalance().compareTo(amount) >= 0) {
            account.setBalance(account.getBalance().subtract(amount));
            accountRepository.save(account);
        } else {
            throw new RuntimeException("Insufficient funds");
        }
    }
    @Transactional
    public AccountResponseDTO updateAccount(Long accountId, AccountUpdateDTO accountUpdateDTO) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (accountUpdateDTO.getBalance() != null) {
            account.setBalance(accountUpdateDTO.getBalance());
        }

        if (accountUpdateDTO.getAccountType() != null) {
            account.setAccountType(accountUpdateDTO.getAccountType());
        }

        Account updatedAccount = accountRepository.save(account);

        return mapToResponseDTO(updatedAccount);
    }

    @Transactional
    public void deleteAccount(Long accountId) {
        if (!accountRepository.existsById(accountId)) {
            throw new RuntimeException("Account not found");
        }
        accountRepository.deleteById(accountId);
    }

    private AccountResponseDTO mapToResponseDTO(Account account) {
        AccountResponseDTO responseDTO = new AccountResponseDTO();
        responseDTO.setId(account.getId());
        responseDTO.setAccountNumber(account.getAccountNumber());
        responseDTO.setBalance(account.getBalance());
        responseDTO.setAccountType(account.getAccountType());
        responseDTO.setClientName(account.getClient().getFirstName());
        responseDTO.setCreatedAt(account.getCreatedAt());
        return responseDTO;
    }
    @Transactional(readOnly = true)
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }
}