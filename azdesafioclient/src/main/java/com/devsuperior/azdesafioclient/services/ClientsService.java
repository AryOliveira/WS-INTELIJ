package com.devsuperior.azdesafioclient.services;

import com.devsuperior.azdesafioclient.dto.ClientsDTO;
import com.devsuperior.azdesafioclient.entities.Clients;
import com.devsuperior.azdesafioclient.repositories.ClientsRepository;
import com.devsuperior.azdesafioclient.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientsService {

    @Autowired
    private ClientsRepository repository;

    // RETORNA OS PRODUDOS POR IDs
    @Transactional(readOnly = true)
    public ClientsDTO findById(Long id) {
        Clients clients = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso Não Encontrado!!!"));
        return new ClientsDTO(clients);
    }

    // RETORNA UMA LISTA DE TODOS OS CLIENTS
    @Transactional(readOnly = true)
    public Page<ClientsDTO> findAll(Pageable pageable) {
        Page<Clients> result = repository.findAll(pageable);
        return result.map(x -> new ClientsDTO(x));
    }

    // INSERINDO DADOS DE CLIENT NO BANCO
    @Transactional
    public ClientsDTO insert(ClientsDTO dto) {

        Clients entity = new Clients();
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.birthDate());
        entity.setChildren(dto.getChildren());
        //SALVANDO A ENTIDADE NO BANCO
        entity = repository.save(entity);
        //RETORNANDO E RECONVERTENDO PARA DTO
        return new ClientsDTO(entity);
    }
}
