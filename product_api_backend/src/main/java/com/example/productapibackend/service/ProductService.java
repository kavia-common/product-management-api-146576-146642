package com.example.productapibackend.service;

import com.example.productapibackend.dto.ProductRequest;
import com.example.productapibackend.dto.ProductResponse;

import java.util.List;

/**
 * Ocean Professional note:
 * Product service interface defining core CRUD currents.
 */
public interface ProductService {

    // PUBLIC_INTERFACE
    ProductResponse create(ProductRequest request);
    // PUBLIC_INTERFACE
    ProductResponse getById(Long id);
    // PUBLIC_INTERFACE
    List<ProductResponse> getAll();
    // PUBLIC_INTERFACE
    ProductResponse update(Long id, ProductRequest request);
    // PUBLIC_INTERFACE
    void delete(Long id);
}
