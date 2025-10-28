package com.bankapp.controller;

import com.bankapp.service.AccountService;
import com.bankapp.service.CardService;
import com.bankapp.service.ClientService;
import com.bankapp.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    private final ClientService clientService;
    private final AccountService accountService;
    private final LoanService loanService;
    private final CardService cardService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("clientCount", clientService.getAllClients().size());
        model.addAttribute("accountCount", accountService.getAllAccounts().size());
        model.addAttribute("pendingLoansCount", loanService.getAllLoans().size());
        model.addAttribute("activeCardsCount", cardService.getAllCards().size());
        return "dashboard";
    }
}