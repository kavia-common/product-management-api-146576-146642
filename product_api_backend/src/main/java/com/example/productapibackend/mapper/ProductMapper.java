package com.example.productapibackend.mapper;

import com.example.productapibackend.dto.ProductRequest;
import com.example.productapibackend.dto.ProductResponse;
import com.example.productapibackend.model.Product;

/**
 * Ocean Professional note:
 * Lightweight mapper illuminating transformation pathways between layers.
 */
public final class ProductMapper {

    private ProductMapper() {}

    // PUBLIC_INTERFACE
    public static ProductResponse toResponse(Product entity) {
        /** Ocean Professional:
         * This is a public function.
         * Converts a Product entity into a ProductResponse DTO for clean API output.
         */
        return new ProductResponse()
                .setId(entity.getId())
                .setName(entity.getName())
                .setPrice(entity.getPrice())
                .setQuantity(entity.getQuantity());
    }

    // PUBLIC_INTERFACE
    public static Product toEntity(ProductRequest request) {
        /** Ocean Professional:
         * This is a public function.
         * Converts a ProductRequest into a new Product entity, leaving id null for persistence.
         */
        Product p = new Product();
        p.setName(request.getName());
        p.setPrice(request.getPrice());
        p.setQuantity(request.getQuantity());
        return p;
    }

    // PUBLIC_INTERFACE
    public static void updateEntity(Product entity, ProductRequest request) {
        /** Ocean Professional:
         * This is a public function.
         * Applies incoming request fields to an existing Product entity.
         */
        entity.setName(request.getName());
        entity.setPrice(request.getPrice());
        entity.setQuantity(request.getQuantity());
    }
}
