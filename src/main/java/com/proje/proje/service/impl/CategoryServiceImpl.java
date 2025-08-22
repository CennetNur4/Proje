package com.proje.proje.service.impl;

import com.proje.proje.entity.Category;
import com.proje.proje.repo.CategoryRepo;
import com.proje.proje.service.CategoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepo.findAll();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Category save(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")     /// /hasRole('ADMIN') ifadesi SecurityContext’te ROLE_ADMIN bekler
    public void deleteById(Long id) {
        if (!categoryRepo.existsById(id)) {
            throw new IllegalArgumentException("Kategori bulunamadı: " + id);
        }
        categoryRepo.deleteById(id);
    }
}