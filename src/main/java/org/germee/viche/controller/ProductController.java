package org.germee.viche.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.germee.viche.dto.ProductRequest;
import org.germee.viche.dto.ProductResponse;
import org.germee.viche.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Lie un produit a une categorie existante.
     */
    @PostMapping("/{productId}/categories/{categoryId}")
    public ProductResponse linkCategory(@PathVariable Long productId, @PathVariable Long categoryId) {
        return productService.linkCategory(productId, categoryId);
    }

    /**
     * Delie un produit d'une categorie.
     */
    @DeleteMapping("/{productId}/categories/{categoryId}")
    public ProductResponse unlinkCategory(@PathVariable Long productId, @PathVariable Long categoryId) {
        return productService.unlinkCategory(productId, categoryId);
    }
}
