package com.bankapp.controller;

import com.bankapp.Dto.CardUpdateDTO;
import com.bankapp.model.Card;
import com.bankapp.service.CardService;
import com.bankapp.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;
    private final ClientService clientService;

    @GetMapping
    public String listCards(Model model) {
        model.addAttribute("cards", cardService.getAllCards());
        return "cards/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("card", new Card());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("cardTypes", List.of("DEBIT", "CREDIT"));
        return "cards/form";
    }

    @PostMapping
    public String createCard(@ModelAttribute Card card) {
        cardService.createCard(card);
        return "redirect:/cards";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("card", cardService.getCardById(id));
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("cardTypes", List.of("DEBIT", "CREDIT"));
        return "cards/form";
    }

    @PostMapping("/{id}")
    public String updateCard(@PathVariable Long id, @ModelAttribute Card card) {
        CardUpdateDTO updateDTO = new CardUpdateDTO();
        updateDTO.setCardType(card.getCardType());
        updateDTO.setExpiryDate(card.getExpiryDate());
        updateDTO.setActive(card.isActive());

        cardService.updateCard(id, updateDTO);
        return "redirect:/cards";
    }

    @PostMapping("/{id}/delete")
    public String deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
        return "redirect:/cards";
    }

    @PostMapping("/{cardNumber}/deactivate")
    public String deactivateCard(@PathVariable String cardNumber) {
        cardService.deactivateCard(cardNumber);
        return "redirect:/cards";
    }
}