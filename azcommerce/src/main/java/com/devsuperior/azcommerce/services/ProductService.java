package com.devsuperior.azcommerce.services;

import com.devsuperior.azcommerce.dto.ProductDTO;
import com.devsuperior.azcommerce.entities.Product;
import com.devsuperior.azcommerce.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;


    public ProductDTO findById(Long id) {
        Product product = repository.findById(id).get();
        return  new ProductDTO(product);
    }
}
