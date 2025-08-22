package com.proje.proje.service.impl;


import com.proje.proje.dto.ProductRequest;
import com.proje.proje.entity.Category;
import com.proje.proje.entity.Product;
import com.proje.proje.mapper.ProductMapper;
import com.proje.proje.repo.CategoryRepo;
import com.proje.proje.repo.ProductRepo;
import com.proje.proje.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service

public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;

    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return productRepo.findById(id);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Product save(Product p) {
        return productRepo.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return productRepo.existsById(id);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(Long id) {
        productRepo.deleteById(id);
    }
}