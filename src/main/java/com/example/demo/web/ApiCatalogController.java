package com.example.demo.web;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/info")
public class ApiCatalogController {

    @GetMapping
    public Map<String, String> getApiCatalog() {
        Map<String, String> catalog = new LinkedHashMap<>();
        catalog.put("brands", "/api/brands");
        catalog.put("categories", "/api/categories");
        catalog.put("products", "/api/products");
        catalog.put("productVariants", "/api/products/{id}/variants");
        catalog.put("customers", "/api/customers");
        catalog.put("customerOrders", "/api/customers/{id}/orders");
        catalog.put("orders", "/api/orders");
        catalog.put("graphql", "/graphql");
        catalog.put("adminProducts", "/api/admin/products");
        catalog.put("adminCategories", "/api/admin/categories");
        catalog.put("adminBrands", "/api/admin/brands");
        return catalog;
    }
}

