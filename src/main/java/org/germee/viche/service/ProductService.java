package org.germee.viche.service;


import lombok.RequiredArgsConstructor;
import org.germee.viche.dto.ProductRequest;
import org.germee.viche.dto.ProductResponse;
import org.germee.viche.exception.ResourceNotFoundException;
import org.germee.viche.model.Category;
import org.germee.viche.model.Product;
import org.germee.viche.repository.CategoryRepository;
import org.germee.viche.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductResponse findById(Long id) {
        return toResponse(getOrThrow(id));
    }

    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        return toResponse(productRepository.save(product));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getOrThrow(id);
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        return toResponse(productRepository.save(product));
    }

    public void delete(Long id) {
        Product product = getOrThrow(id);
        productRepository.delete(product);
    }

    public ProductResponse linkCategory(Long productId, Long categoryId) {
        Product product = getOrThrow(productId);
        Category category = getCategoryOrThrow(categoryId);
        product.addCategory(category);
        return toResponse(productRepository.save(product));
    }

    public ProductResponse unlinkCategory(Long productId, Long categoryId) {
        Product product = getOrThrow(productId);
        Category category = getCategoryOrThrow(categoryId);
        product.removeCategory(category);
        return toResponse(productRepository.save(product));
    }

    private Product getOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id " + id));
    }

    private Category getCategoryOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categorie introuvable avec l'id " + id));
    }

    private ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .categoryIds(product.getCategories().stream().map(Category::getId).toList())
                .build();
    }
}