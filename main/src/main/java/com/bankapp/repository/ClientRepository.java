package com.bankapp.repository;

import com.bankapp.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Client findByEmail(String email);
    Optional<Client> findById(Long id);
}