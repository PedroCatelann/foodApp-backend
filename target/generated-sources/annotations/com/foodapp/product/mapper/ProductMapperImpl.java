package com.foodapp.product.mapper;

import com.foodapp.product.domain.Product;
import com.foodapp.product.dto.ProductRequest;
import com.foodapp.product.dto.ProductResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T15:13:17-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (GraalVM Community)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponse.ProductResponseBuilder productResponse = ProductResponse.builder();

        productResponse.id( product.getId() );
        productResponse.restaurantId( product.getRestaurantId() );
        productResponse.name( product.getName() );
        productResponse.description( product.getDescription() );
        productResponse.price( product.getPrice() );
        productResponse.imageUrl( product.getImageUrl() );
        productResponse.category( product.getCategory() );
        productResponse.isAvailable( product.getIsAvailable() );
        productResponse.createdAt( product.getCreatedAt() );

        return productResponse.build();
    }

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product product = new Product();

        product.setRestaurantId( request.getRestaurantId() );
        product.setName( request.getName() );
        product.setDescription( request.getDescription() );
        product.setPrice( request.getPrice() );
        product.setImageUrl( request.getImageUrl() );
        product.setCategory( request.getCategory() );
        product.setIsAvailable( request.getIsAvailable() );

        return product;
    }

    @Override
    public void updateEntity(Product product, ProductRequest request) {
        if ( request == null ) {
            return;
        }

        product.setRestaurantId( request.getRestaurantId() );
        product.setName( request.getName() );
        product.setDescription( request.getDescription() );
        product.setPrice( request.getPrice() );
        product.setImageUrl( request.getImageUrl() );
        product.setCategory( request.getCategory() );
        product.setIsAvailable( request.getIsAvailable() );
    }
}
