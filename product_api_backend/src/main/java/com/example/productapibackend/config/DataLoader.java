package com.example.productapibackend.config;

import com.example.productapibackend.model.Product;
import com.example.productapibackend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

/**
 * Ocean Professional note:
 * Seeds the in-memory store with sample products to make first contact delightful.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Product(null, "Ocean Blue Mug", new BigDecimal("12.99"), 100));
                repository.save(new Product(null, "Amber Accent Notebook", new BigDecimal("7.50"), 250));
            }
        };
    }
}
