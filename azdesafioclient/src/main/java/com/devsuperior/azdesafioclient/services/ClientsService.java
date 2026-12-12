package com.devsuperior.azdesafioclient.services;

import com.devsuperior.azdesafioclient.dto.ClientsDTO;
import com.devsuperior.azdesafioclient.entities.Clients;
import com.devsuperior.azdesafioclient.repositories.ClientsRepository;
import com.devsuperior.azdesafioclient.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientsService {

    @Autowired
    private ClientsRepository repository;

    @Transactional(readOnly = true)
    public ClientsDTO findById(Long id) {
        Clients clients = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso Não Encontrado!!!"));
        return new ClientsDTO(clients);
    }
}
