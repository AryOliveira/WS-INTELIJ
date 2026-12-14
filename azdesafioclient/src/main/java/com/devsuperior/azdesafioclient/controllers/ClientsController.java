package com.devsuperior.azdesafioclient.controllers;

import com.devsuperior.azdesafioclient.dto.ClientsDTO;
import com.devsuperior.azdesafioclient.entities.Clients;
import com.devsuperior.azdesafioclient.repositories.ClientsRepository;
import com.devsuperior.azdesafioclient.services.ClientsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

//Controla para responder pela Web
@RestController
//Controla para responder pela Rota
@RequestMapping(value = "/clients")
public class ClientsController {

    //INJETANDO COMPONENTE CLIENTS RESPOSITORY
    @Autowired
    private ClientsService service;

    //CONTROLA PARA RESPONDER PELA REQUISIÇÃO GET QUE RETORNA UMA STRING
    @GetMapping(value = "/{id}")
    public ResponseEntity<ClientsDTO> findById(@PathVariable Long id) {
      ClientsDTO dto = service.findById(id);
      return ResponseEntity.ok(dto);
    }

    //PEGA UMA LISTA DE CLIENTES PAGINADOS
    @GetMapping
    public ResponseEntity<Page<ClientsDTO>> findAll(Pageable pageable) {
        Page<ClientsDTO> dto = service.findAll(pageable);
        return ResponseEntity.ok(dto);
    }

    //INSERE CLIENTE NO BANCO E NO CORPO DA REQUISIÇÃO
    @PostMapping
    public ResponseEntity<ClientsDTO> insert(@Valid @RequestBody ClientsDTO dto) {
        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }
    //ATUALIZA REQUISIÇÃO CLIENT
    @PutMapping(value = "/{id}")
    public ResponseEntity<ClientsDTO> update(@PathVariable Long id, @Valid @RequestBody ClientsDTO dto ) {
        dto = service.update(id, dto);
        return ResponseEntity.ok(dto);
    }

    //DELETA CLIENT POR ID
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}

