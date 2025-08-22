package com.proje.proje.dto;

import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class ProductRequest {

    private String name;

    @NotNull
    private Double price;

    @NotNull
    private Long categoryId;
}
