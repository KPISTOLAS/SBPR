package com.example.demo.product.service;

import com.example.demo.product.dto.CreateProductRequest;
import com.example.demo.product.dto.ProductVariantView;
import com.example.demo.product.dto.ProductView;
import com.example.demo.product.dto.UpdateProductRequest;
import com.example.demo.product.entity.Product;
import com.example.demo.product.exception.ProductNotFoundException;
import com.example.demo.product.mapper.ProductMapper;
import com.example.demo.product.repository.ProductRepository;
import com.example.demo.product.repository.ProductVariantRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper mapper;
    private final ProductVariantRepository productVariantRepository;

    public ProductService(ProductRepository productRepository,
                          ProductMapper mapper,
                          ProductVariantRepository productVariantRepository) {
        this.productRepository = productRepository;
        this.mapper = mapper;
        this.productVariantRepository = productVariantRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductView> findAllActive() {
        return findByStatus("active");
    }

    @Transactional(readOnly = true)
    public List<ProductView> findAll() {
        return productRepository.findAll().stream()
                .map(mapper::toView)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductView> findByStatus(String status) {
        if (status == null || status.isBlank()) {
            return findAll();
        }
        return productRepository.findByStatus(status).stream()
                .map(mapper::toView)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductView findById(Long id) {
        return productRepository.findById(id)
                .map(mapper::toView)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<ProductVariantView> findVariantsByProduct(Long productId) {
        return productVariantRepository.findByProductId(productId).stream()
                .map(mapper::toVariantView)
                .toList();
    }

    @Transactional
    public ProductView createProduct(CreateProductRequest request) {
        Product product = mapper.toEntity(request);
        product.setStatus(request.status() != null ? request.status() : "active");
        Product saved = productRepository.save(product);
        return mapper.toView(saved);
    }

    @Transactional
    public ProductView updateProduct(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        mapper.updateEntity(product, request);
        return mapper.toView(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }
}

