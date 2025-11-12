package com.example.demo.product.service;

import com.example.demo.product.dto.UpsertBrandRequest;
import com.example.demo.product.entity.Brand;
import com.example.demo.product.repository.BrandRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Transactional(readOnly = true)
    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    @Transactional
    public Brand create(UpsertBrandRequest request) {
        Brand brand = new Brand(request.name());
        return brandRepository.save(brand);
    }

    @Transactional
    public Brand update(Long id, UpsertBrandRequest request) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> notFound(id));
        brand.setName(request.name());
        return brand;
    }

    @Transactional
    public void delete(Long id) {
        if (!brandRepository.existsById(id)) {
            throw notFound(id);
        }
        brandRepository.deleteById(id);
    }

    private ResponseStatusException notFound(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Brand with id %d not found".formatted(id));
    }
}

