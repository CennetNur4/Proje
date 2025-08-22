package com.proje.proje.service;
import com.proje.proje.dto.ProductRequest;
import com.proje.proje.entity.Product;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


public interface ProductService {
    
    Optional<Product> findById(Long id);

    Product save(Product p);

    boolean existsById(Long id);

    void deleteById(Long id);

    List<Product> findAll();

}
