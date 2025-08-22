package com.proje.proje.mapper;

import com.proje.proje.dto.CategoryRequest;
import com.proje.proje.dto.CategoryResponse;
import com.proje.proje.entity.Category;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // Create: Request -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true) // parentId'yi serviste set edeceğiz
    @Mapping(target = "products", ignore = true) // varsa ilişkiyi serviste/hibernate yönetir
    Category toEntity(CategoryRequest dto);

    // Read: Entity -> Response
    @Mapping(target = "parentId", source = "parent.id")
    @Mapping(target = "parentName", source = "parent.name")
    @Mapping(target = "productCount",
            expression = "java(category.getProducts() == null ? null : category.getProducts().size())")
    CategoryResponse toResponse(Category category);

    // Update: null gelen alanları dokunmadan bırak (partial update)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true) // parentId serviste yönetilecek
    @Mapping(target = "products", ignore = true)
    void updateFromRequest(CategoryRequest dto, @MappingTarget Category entity);
}