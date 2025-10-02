package com.example.productapibackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Ocean Professional note:
 * Response shape for Product details returned by the API.
 */
@Schema(name = "ProductResponse", description = "Product data returned by the API.")
public class ProductResponse {

    @Schema(description = "Unique identifier", example = "1")
    private Long id;

    @Schema(description = "Product name", example = "Ocean Blue Mug")
    private String name;

    @Schema(description = "Unit price", example = "12.99")
    private BigDecimal price;

    @Schema(description = "Quantity in stock", example = "100")
    private Integer quantity;

    public ProductResponse() {}

    public ProductResponse(Long id, String name, BigDecimal price, Integer quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public ProductResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public ProductResponse setName(String name) {
        this.name = name;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public ProductResponse setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public ProductResponse setQuantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }
}
