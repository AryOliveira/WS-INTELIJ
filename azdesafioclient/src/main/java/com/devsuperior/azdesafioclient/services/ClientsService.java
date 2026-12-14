package com.devsuperior.azdesafioclient.services;

import com.devsuperior.azdesafioclient.dto.ClientsDTO;
import com.devsuperior.azdesafioclient.entities.Clients;
import com.devsuperior.azdesafioclient.repositories.ClientsRepository;
import com.devsuperior.azdesafioclient.services.exceptions.DatabaseException;
import com.devsuperior.azdesafioclient.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class ClientsService {

    @Autowired
    private ClientsRepository repository;

    // RETORNA OS PRODUDOS POR IDs
    @Transactional(readOnly = true)
    public ClientsDTO findById(Long id){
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
        try {
            Clients entity = repository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            //ATUALIZANDO A ENTIDADE NO BANCO
            entity = repository.save(entity);
            //RETORNANDO E RECONVERTENDO PARA DTO
            return new ClientsDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new  ResourceNotFoundException("Recurso Não Encontrado");
        }
    }

    private void copyDtoToEntity(ClientsDTO dto, Clients entity) {
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
    }

    // DELETA UM CLIENT POR ID
    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado!");
        }
        try {
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Falha de Integridade Referencial");
        }
    }

}
