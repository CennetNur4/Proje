package com.proje.proje.service;

import com.proje.proje.entity.Category;

import java.util.List;

public interface CategoryService {
    
    List<Category> findAll();

    Category save(Category category);

    void deleteById(Long id);
}
