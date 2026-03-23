package com.foodapp.product.mapper;

import com.foodapp.product.domain.Product;
import com.foodapp.product.dto.ProductRequest;
import com.foodapp.product.dto.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponse(Product product);
    Product toEntity(ProductRequest request);
    void updateEntity(@MappingTarget Product product, ProductRequest request);
}

