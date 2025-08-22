package com.proje.proje.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
public class CategoryRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 255)
    private String description;

    // Hiyerarşi istiyorsan kullan; istemiyorsan silebilirsin
    private Long parentId; // opsiyonel
}