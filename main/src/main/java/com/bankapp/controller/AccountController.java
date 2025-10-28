package com.bankapp.controller;

import com.bankapp.Dto.AccountUpdateDTO;
import com.bankapp.model.Account;
import com.bankapp.service.AccountService;
import com.bankapp.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    private final ClientService clientService;

    // Liste des comptes
    @GetMapping
    public String listAccounts(Model model) {
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "accounts/list";
    }

    // Afficher formulaire de création
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("clients", clientService.getAllClients());
        return "accounts/form";
    }

    // Afficher formulaire d'édition
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("account", accountService.getAccountById(id));
        model.addAttribute("clients", clientService.getAllClients());
        return "accounts/form";
    }

    // Traiter la création
    @PostMapping
    public String createAccount(@ModelAttribute Account account) {
        accountService.createAccount(account);
        return "redirect:/accounts";
    }

    // Traiter la mise à jour
    @PostMapping("/{id}")
    public String updateAccount(@PathVariable Long id, @ModelAttribute Account account) {
        AccountUpdateDTO updateDTO = new AccountUpdateDTO();
        updateDTO.setBalance(account.getBalance());
        updateDTO.setAccountType(account.getAccountType());
        accountService.updateAccount(id, updateDTO);
        return "redirect:/accounts";
    }

    // Traiter la suppression
    @PostMapping("/{id}/delete")
    public String deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return "redirect:/accounts";
    }
}