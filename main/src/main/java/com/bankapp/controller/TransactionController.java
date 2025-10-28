package com.bankapp.controller;

import com.bankapp.model.Account;
import com.bankapp.model.Transaction;
import com.bankapp.service.AccountService;
import com.bankapp.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;
    private final AccountService accountService;

    // Point d'entrée principal pour les opérations
    @GetMapping("/operations")
    public String operationsHome() {
        List<Account> accounts = accountService.getAllAccounts();
        if (!accounts.isEmpty()) {
            return "redirect:/accounts/" + accounts.get(0).getId() + "/transactions";
        }
        return "redirect:/accounts";
    }

    // Gestion des transactions par compte
    @GetMapping("/accounts/{accountId}/transactions")
    public String listTransactions(@PathVariable Long accountId, Model model) {
        model.addAttribute("account", accountService.getAccountById(accountId));
        model.addAttribute("transactions", transactionService.getTransactionsByAccount(accountId));
        return "transactions/list";
    }

    @GetMapping("/accounts/{accountId}/transactions/deposit")
    public String showDepositForm(@PathVariable Long accountId, Model model) {
        model.addAttribute("accountId", accountId);
        model.addAttribute("transaction", new Transaction());
        return "transactions/deposit";
    }

    @PostMapping("/accounts/{accountId}/transactions/deposit")
    public String processDeposit(@PathVariable Long accountId,
                                 @RequestParam BigDecimal amount,
                                 @RequestParam String description) {
        transactionService.createDeposit(accountId, amount, description);
        return "redirect:/accounts/" + accountId + "/transactions";
    }

    @GetMapping("/accounts/{accountId}/transactions/withdrawal")
    public String showWithdrawalForm(@PathVariable Long accountId, Model model) {
        model.addAttribute("accountId", accountId);
        model.addAttribute("transaction", new Transaction());
        return "transactions/withdrawal";
    }

    @PostMapping("/accounts/{accountId}/transactions/withdrawal")
    public String processWithdrawal(@PathVariable Long accountId,
                                    @RequestParam BigDecimal amount,
                                    @RequestParam String description) {
        transactionService.createWithdrawal(accountId, amount, description);
        return "redirect:/accounts/" + accountId + "/transactions";
    }

    @GetMapping("/accounts/{accountId}/transactions/transfer")
    public String showTransferForm(@PathVariable Long accountId, Model model) {
        model.addAttribute("accountId", accountId);
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "transactions/transfer";
    }

    @PostMapping("/accounts/{accountId}/transactions/transfer")
    public String processTransfer(@PathVariable Long accountId,
                                  @RequestParam Long toAccountId,
                                  @RequestParam BigDecimal amount,
                                  @RequestParam String description) {
        transactionService.createTransfer(accountId, toAccountId, amount, description);
        return "redirect:/accounts/" + accountId + "/transactions";
    }
}