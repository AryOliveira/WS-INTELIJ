package com.devsuperior.azcommerce.repositories;

import com.devsuperior.azcommerce.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
