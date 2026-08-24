package org.germee.viche.service;

import lombok.RequiredArgsConstructor;
import org.germee.viche.dto.CategoryRequest;
import org.germee.viche.dto.CategoryResponse;
import org.germee.viche.exception.ResourceNotFoundException;
import org.germee.viche.model.Category;
import org.germee.viche.model.Product;
import org.germee.viche.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public CategoryResponse findById(Long id) {
        return toResponse(getOrThrow(id));
    }

    public CategoryResponse create(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        if (request.getParentId() != null) {
            Category parent = getOrThrow(request.getParentId());
            parent.addChild(category);
        }

        return toResponse(categoryRepository.save(category));
    }

    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = getOrThrow(id);
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        Long currentParentId = category.getParent() != null ? category.getParent().getId() : null;
        if (request.getParentId() == null) {
            if (category.getParent() != null) {
                category.getParent().removeChild(category);
            }
        } else if (!request.getParentId().equals(currentParentId)) {
            if (request.getParentId().equals(id)) {
                throw new IllegalArgumentException("Une categorie ne peut pas etre sa propre categorie parente");
            }
            if (category.getParent() != null) {
                category.getParent().removeChild(category);
            }
            Category newParent = getOrThrow(request.getParentId());
            newParent.addChild(category);
        }

        return toResponse(categoryRepository.save(category));
    }

    public void delete(Long id) {
        Category category = getOrThrow(id);
        categoryRepository.delete(category);
    }

    private Category getOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categorie introuvable avec l'id " + id));
    }

    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .parentId(category.getParent() != null ? category.getParent().getId() : null)
                .childrenIds(category.getChildren().stream().map(Category::getId).toList())
                .productIds(category.getProducts().stream().map(Product::getId).toList())
                .build();
    }
}