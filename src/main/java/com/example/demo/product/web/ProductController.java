package com.example.demo.product.web;

import com.example.demo.product.dto.CreateProductRequest;
import com.example.demo.product.dto.ProductVariantView;
import com.example.demo.product.dto.ProductView;
import com.example.demo.product.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductView> getProducts(@RequestParam(required = false) String status) {
        if (status == null || status.isBlank()) {
            return productService.findAll();
        }
        return productService.findByStatus(status);
    }

    @GetMapping("/{id}")
    public ProductView getProduct(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductView createProduct(@Valid @RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping("/{id}/variants")
    public List<ProductVariantView> getProductVariants(@PathVariable Long id) {
        return productService.findVariantsByProduct(id);
    }
}

