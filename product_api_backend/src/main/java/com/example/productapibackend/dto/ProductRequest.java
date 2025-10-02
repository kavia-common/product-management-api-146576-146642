package com.example.productapibackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Ocean Professional note:
 * Request shape for creating or updating a Product.
 * Validations ensure data integrity from the edge inward.
 */
@Schema(name = "ProductRequest", description = "Payload to create or update a product.")
public class ProductRequest {

    @Schema(description = "Human-readable product name", example = "Ocean Blue Mug")
    @NotBlank(message = "Product name is required")
    private String name;

    @Schema(description = "Unit price (non-negative decimal)", example = "12.99")
    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be non-negative")
    private BigDecimal price;

    @Schema(description = "Available quantity in stock", example = "100")
    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity must be non-negative")
    private Integer quantity;

    public ProductRequest() {
    }

    public ProductRequest(String name, BigDecimal price, Integer quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
