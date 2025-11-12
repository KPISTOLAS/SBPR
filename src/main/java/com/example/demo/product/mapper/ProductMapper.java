package com.example.demo.product.mapper;

import com.example.demo.product.dto.CreateProductRequest;
import com.example.demo.product.dto.ProductVariantView;
import com.example.demo.product.dto.ProductView;
import com.example.demo.product.dto.UpdateProductRequest;
import com.example.demo.product.entity.Brand;
import com.example.demo.product.entity.Category;
import com.example.demo.product.entity.Product;
import com.example.demo.product.entity.ProductVariant;
import com.example.demo.product.exception.ReferenceNotFoundException;
import com.example.demo.product.repository.BrandRepository;
import com.example.demo.product.repository.CategoryRepository;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;

    public ProductMapper(BrandRepository brandRepository, CategoryRepository categoryRepository) {
        this.brandRepository = brandRepository;
        this.categoryRepository = categoryRepository;
    }

    public ProductView toView(Product product) {
        return new ProductView(
                product.getId(),
                product.getTitle(),
                product.getBrand() != null ? product.getBrand().getName() : null,
                product.getCategory() != null ? product.getCategory().getName() : null,
                product.getDescription(),
                product.getOriginalPrice(),
                product.getSalePrice(),
                product.getThumbnail(),
                product.getStatus()
        );
    }

    public Product toEntity(CreateProductRequest request) {
        Product product = new Product();
        product.setTitle(request.title());
        product.setDescription(request.description());
        product.setOriginalPrice(defaultPrice(request.originalPrice()));
        product.setSalePrice(request.salePrice());
        product.setThumbnail(request.thumbnail());
        product.setStatus(request.status());

        if (request.brandId() != null) {
            Brand brand = brandRepository.findById(request.brandId())
                    .orElseThrow(() -> new ReferenceNotFoundException("brand", request.brandId()));
            product.setBrand(brand);
        }

        if (request.categoryId() != null) {
            Category category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new ReferenceNotFoundException("category", request.categoryId()));
            product.setCategory(category);
        }

        return product;
    }

    public void updateEntity(Product product, UpdateProductRequest request) {
        if (request.title() != null) {
            product.setTitle(request.title());
        }
        if (request.description() != null) {
            product.setDescription(request.description());
        }
        if (request.originalPrice() != null) {
            product.setOriginalPrice(request.originalPrice());
        }
        if (request.salePrice() != null) {
            product.setSalePrice(request.salePrice());
        }
        if (request.thumbnail() != null) {
            product.setThumbnail(request.thumbnail());
        }
        if (request.status() != null) {
            product.setStatus(request.status());
        }

        if (request.brandId() != null) {
            Brand brand = brandRepository.findById(request.brandId())
                    .orElseThrow(() -> new ReferenceNotFoundException("brand", request.brandId()));
            product.setBrand(brand);
        }

        if (request.categoryId() != null) {
            Category category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new ReferenceNotFoundException("category", request.categoryId()));
            product.setCategory(category);
        }
    }

    public ProductVariantView toVariantView(ProductVariant variant) {
        return new ProductVariantView(
                variant.getId(),
                variant.getSku(),
                variant.getPrice(),
                variant.getStock()
        );
    }

    private BigDecimal defaultPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("originalPrice is required");
        }
        return price;
    }
}

