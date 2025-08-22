package com.proje.proje.mapper;

import com.proje.proje.dto.ProductRequest;
import com.proje.proje.dto.ProductResponse;
import com.proje.proje.entity.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")         ///Spring bean’i yapar.@Autowired private ProductMapper mapper;
public interface ProductMapper {
    // Entity -> Response (nested alandan düz alana)
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse toResponse(Product entity);

    List<ProductResponse> toResponseList(List<Product> entities);

    // Request -> Entity (create)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)   // categoryName'den Category bulmayı serviste yapacağız
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Product toEntity(ProductRequest req);

    // Request -> Entity (partial update)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "category", ignore = true)
    void updateFromRequest(ProductRequest req, @MappingTarget Product entity);

}