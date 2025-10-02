package com.example.productapibackend.controller;

import com.example.productapibackend.dto.ProductRequest;
import com.example.productapibackend.dto.ProductResponse;
import com.example.productapibackend.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Ocean Professional note:
 * Product API Controller — a calm surface for powerful CRUD currents beneath.
 */
@RestController
@RequestMapping(path = "/api/products", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Products", description = "Endpoints to manage products: create, read, update, delete")
@OpenAPIDefinition(
        info = @Info(
                title = "Product Management API",
                version = "1.0.0",
                description = "Modern REST API for managing products with blue-sky clarity and amber accents.",
                contact = @Contact(name = "Product API Team", email = "support@example.com")
        )
)
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // PUBLIC_INTERFACE
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create product",
            description = "Registers a new product with name, price, and quantity.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Created",
                            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Validation error")
            }
    )
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        /** Ocean Professional:
         * This is a public function.
         * Endpoint to create a new product; returns the created resource representation.
         */
        ProductResponse created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUBLIC_INTERFACE
    @GetMapping("/{id}")
    @Operation(
            summary = "Get product by id",
            description = "Fetches a single product using its identifier.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "OK",
                            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Not found")
            }
    )
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        /** Ocean Professional:
         * This is a public function.
         * Endpoint to retrieve a product by id.
         */
        return ResponseEntity.ok(service.getById(id));
    }

    // PUBLIC_INTERFACE
    @GetMapping
    @Operation(
            summary = "List products",
            description = "Returns a collection of all products available.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "OK")
            }
    )
    public ResponseEntity<List<ProductResponse>> getAll() {
        /** Ocean Professional:
         * This is a public function.
         * Endpoint to list all products.
         */
        return ResponseEntity.ok(service.getAll());
    }

    // PUBLIC_INTERFACE
    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Update product",
            description = "Updates name, price, and quantity of a product by id.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "OK",
                            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Validation error"),
                    @ApiResponse(responseCode = "404", description = "Not found")
            }
    )
    public ResponseEntity<ProductResponse> update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        /** Ocean Professional:
         * This is a public function.
         * Endpoint to replace fields of an existing product by id.
         */
        return ResponseEntity.ok(service.update(id, request));
    }

    // PUBLIC_INTERFACE
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete product",
            description = "Removes a product permanently by id.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "No Content"),
                    @ApiResponse(responseCode = "404", description = "Not found")
            }
    )
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        /** Ocean Professional:
         * This is a public function.
         * Endpoint to delete a product by id; returns no content when successful.
         */
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
