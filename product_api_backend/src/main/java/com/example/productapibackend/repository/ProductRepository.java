package com.example.productapibackend.repository;

import com.example.productapibackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Ocean Professional note:
 * Repository anchor for Product persistence operations with Spring Data JPA.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
