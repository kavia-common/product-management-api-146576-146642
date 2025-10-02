package com.example.productapibackend.exception;

/**
 * Ocean Professional note:
 * Signals that a Product resource could not be located.
 */
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
