package com.example.productapibackend.service.impl;

import com.example.productapibackend.dto.ProductRequest;
import com.example.productapibackend.dto.ProductResponse;
import com.example.productapibackend.exception.ProductNotFoundException;
import com.example.productapibackend.mapper.ProductMapper;
import com.example.productapibackend.model.Product;
import com.example.productapibackend.repository.ProductRepository;
import com.example.productapibackend.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Ocean Professional note:
 * Service implementation with transactional rigor and lucid mapping.
 */
@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product entity = ProductMapper.toEntity(request);
        Product saved = repository.save(entity);
        return ProductMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        return ProductMapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAll() {
        return repository.findAll().stream().map(ProductMapper::toResponse).toList();
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product existing = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        ProductMapper.updateEntity(existing, request);
        Product saved = repository.save(existing);
        return ProductMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Product existing = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        repository.delete(existing);
    }
}
