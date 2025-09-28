package com.learning.springboot.CRUDJpa.repository;

import com.learning.springboot.CRUDJpa.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
