package com.devsuperior.azdesafioclient.repositories;

import com.devsuperior.azdesafioclient.entities.Clients;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Componete de Interface para acessar o dados dos Clients
public interface ClientsRepository extends JpaRepository<Clients, Long> {
    List<Clients> id(Long id);
}
