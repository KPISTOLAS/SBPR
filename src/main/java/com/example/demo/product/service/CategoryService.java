package com.example.demo.product.service;

import com.example.demo.product.dto.UpsertCategoryRequest;
import com.example.demo.product.entity.Category;
import com.example.demo.product.repository.CategoryRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Transactional
    public Category create(UpsertCategoryRequest request) {
        Category category = new Category();
        applyData(category, request);
        return categoryRepository.save(category);
    }

    @Transactional
    public Category update(Long id, UpsertCategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> notFound(id));
        applyData(category, request);
        return category;
    }

    @Transactional
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw notFound(id);
        }
        categoryRepository.deleteById(id);
    }

    private void applyData(Category category, UpsertCategoryRequest request) {
        category.setName(request.name());
        category.setDescription(request.description());
        category.setStatus(request.status());

        if (request.parentId() != null) {
            if (category.getId() != null && category.getId().equals(request.parentId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category cannot be its own parent");
            }
            Category parent = categoryRepository.findById(request.parentId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Parent category with id %d not found".formatted(request.parentId())));
            category.setParent(parent);
        } else {
            category.setParent(null);
        }
    }

    private ResponseStatusException notFound(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Category with id %d not found".formatted(id));
    }
}

