package com.example.demo.graphql;

import com.example.demo.customer.dto.CustomerView;
import com.example.demo.customer.service.CustomerService;
import com.example.demo.order.dto.OrderView;
import com.example.demo.order.service.OrderService;
import com.example.demo.product.dto.ProductVariantView;
import com.example.demo.product.dto.ProductView;
import com.example.demo.product.entity.Brand;
import com.example.demo.product.entity.Category;
import com.example.demo.product.service.BrandService;
import com.example.demo.product.service.CategoryService;
import com.example.demo.product.service.ProductService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CatalogGraphQLController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final BrandService brandService;
    private final OrderService orderService;
    private final CustomerService customerService;

    public CatalogGraphQLController(ProductService productService,
                                    CategoryService categoryService,
                                    BrandService brandService,
                                    OrderService orderService,
                                    CustomerService customerService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.brandService = brandService;
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @QueryMapping
    public List<ProductView> products(@Argument String status) {
        return productService.findByStatus(status);
    }

    @QueryMapping
    public ProductView product(@Argument Long id) {
        return productService.findById(id);
    }

    @QueryMapping
    public List<ProductVariantView> productVariants(@Argument Long productId) {
        return productService.findVariantsByProduct(productId);
    }

    @QueryMapping
    public List<Category> categories() {
        return categoryService.findAll();
    }

    @QueryMapping
    public List<Brand> brands() {
        return brandService.findAll();
    }

    @QueryMapping
    public List<OrderView> orders() {
        return orderService.findAll();
    }

    @QueryMapping
    public OrderView order(@Argument Long id) {
        return orderService.findById(id);
    }

    @QueryMapping
    public List<CustomerView> customers() {
        return customerService.findAll();
    }
}

