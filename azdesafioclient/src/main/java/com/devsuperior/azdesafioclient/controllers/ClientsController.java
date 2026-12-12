package com.devsuperior.azdesafioclient.controllers;

import com.devsuperior.azdesafioclient.dto.ClientsDTO;
import com.devsuperior.azdesafioclient.entities.Clients;
import com.devsuperior.azdesafioclient.repositories.ClientsRepository;
import com.devsuperior.azdesafioclient.services.ClientsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

//Controla para responder pela Web
@RestController
//Controla para responder pela Rota
@RequestMapping(value = "/clients")
public class ClientsController {

    //INGETANDO COMPONENTE CLIENTS RESPOSITORY
    @Autowired
    private ClientsService service;

    //CONTROLA PARA RESPONDER PELA REQUISIÇÃO GET QUE RETORNA UMA STRING
    @GetMapping(value = "/{id}")
    public ClientsDTO findById(@PathVariable Long id) {
      return service.findById(id);
    }

    //CONTROLA PARA RESPONDER UMA LISTA DE CLIENTES PAGINADOS
    @GetMapping
    public Page<ClientsDTO> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

}

