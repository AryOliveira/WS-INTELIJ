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
        copyDtoToEntity(dto, entity);
        //ISERINDO A ENTIDADE NO BANCO
        entity = repository.save(entity);
        //RETORNANDO E RECONVERTENDO PARA DTO
        return new ClientsDTO(entity);
    }
    //ATUALIZANDO DADOS DE CLIENT NO BANCO
    @Transactional
    public ClientsDTO update(Long id, ClientsDTO dto) {

        Clients entity = repository.getReferenceById(id);
        copyDtoToEntity(dto, entity);
        //ATUALIZANDO A ENTIDADE NO BANCO
        entity = repository.save(entity);
        //RETORNANDO E RECONVERTENDO PARA DTO
        return new ClientsDTO(entity);
    }

    private void copyDtoToEntity(ClientsDTO dto, Clients entity) {
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.birthDate());
        entity.setChildren(dto.getChildren());
    }

    // DELETA UM CLIENT POR ID
    @Transactional
    public void delete(long id) {
        repository.deleteById(id);
    }

}
