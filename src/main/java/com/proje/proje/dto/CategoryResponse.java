package com.proje.proje.dto;

import lombok.Data;

@Data
public class CategoryResponse {
    private Long id;
    private String name;
    private String description;

    // Hiyerarşi bilgisi (varsa)
    private Long parentId;     // entity.getParent().getId()
    private String parentName; // entity.getParent().getName()

    // İstersen özet bilgi olarak ürün sayısı döndürebilirsin
    private Integer productCount; // entity.getProducts().size()
}