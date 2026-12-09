package com.devsuperior.azcommerce.services;

import com.devsuperior.azcommerce.dto.ProductDTO;
import com.devsuperior.azcommerce.entities.Product;
import com.devsuperior.azcommerce.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    //@Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        Product product = repository.findById(id).get();
        return  new ProductDTO(product);
    }

    //@Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable) {
        Page<Product> result = repository.findAll(pageable);
        return result.map(x -> new ProductDTO((x)));
    }
}
