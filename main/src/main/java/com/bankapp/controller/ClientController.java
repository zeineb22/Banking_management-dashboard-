package com.bankapp.controller;

import com.bankapp.model.Client;
import com.bankapp.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients/list";
    }

    //add
    @GetMapping("/new")
    public String newClientForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    @PostMapping
    public String createClient(@ModelAttribute Client client) {
        clientService.createClient(client);
        return "redirect:/clients";
    }


    //update
    @GetMapping("/{id}/edit")
    public String editClientForm(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id);
        model.addAttribute("client", client);
        return "clients/form";
    }

    @PostMapping("/save")
    public String saveClient(@ModelAttribute Client client) {
        if (client.getId() != null) {
            // Mise à jour
            clientService.updateClient(client.getId(), client);
        } else {
            // Création
            clientService.createClient(client);
        }
        return "redirect:/clients";
    }

    //delete
    @PostMapping("/{id}/delete")
    public String deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id); // Appel à la méthode de suppression dans le service
        return "redirect:/clients"; // Redirige vers la liste des clients après suppression
    }

}