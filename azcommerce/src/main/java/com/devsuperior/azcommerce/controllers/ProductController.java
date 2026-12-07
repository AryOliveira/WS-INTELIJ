package com.devsuperior.azcommerce.controllers;

import com.devsuperior.azcommerce.dto.ProductDTO;
import com.devsuperior.azcommerce.entities.Product;
import com.devsuperior.azcommerce.repositories.ProductRepository;
import com.devsuperior.azcommerce.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping(value = "/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping(value ="/{id}")
    public ProductDTO findById(@PathVariable Long id) {
       ProductDTO dto = service.findById(id);
        return dto;
    }
}

