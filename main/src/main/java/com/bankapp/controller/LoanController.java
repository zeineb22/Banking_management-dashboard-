package com.bankapp.controller;

import com.bankapp.model.Loan;
import com.bankapp.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.bankapp.service.ClientService;

@Controller
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;
    private final ClientService clientService;


    //list
    @GetMapping
    public String listLoans(Model model) {
        model.addAttribute("loans", loanService.getAllLoans());
        return "loans/list";
    }

    //ajout
    @GetMapping("/apply")
    public String loanApplicationForm(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("clients", clientService.getAllClients()); // Vous aurez besoin d'injecter ClientService
        return "loans/apply";
    }


    @PostMapping("/apply")
    public String applyForLoan(@ModelAttribute Loan loan) {
        loanService.applyForLoan(loan);
        return "redirect:/loans";
    }

    //update
    @PostMapping("/{id}/process")
    public String processLoan(@PathVariable Long id, @RequestParam String status) {
        loanService.processLoanApplication(id, status);
        return "redirect:/loans";
    }


    //delete
    @PostMapping("/{id}/delete")
    public String deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return "redirect:/loans";
    }

}