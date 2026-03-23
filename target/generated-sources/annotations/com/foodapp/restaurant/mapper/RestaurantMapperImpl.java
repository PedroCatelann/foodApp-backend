package com.foodapp.restaurant.mapper;

import com.foodapp.restaurant.domain.Restaurant;
import com.foodapp.restaurant.dto.RestaurantRequest;
import com.foodapp.restaurant.dto.RestaurantResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T15:13:17-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (GraalVM Community)"
)
@Component
public class RestaurantMapperImpl implements RestaurantMapper {

    @Override
    public RestaurantResponse toResponse(Restaurant restaurant) {
        if ( restaurant == null ) {
            return null;
        }

        RestaurantResponse.RestaurantResponseBuilder restaurantResponse = RestaurantResponse.builder();

        restaurantResponse.id( restaurant.getId() );
        restaurantResponse.name( restaurant.getName() );
        restaurantResponse.description( restaurant.getDescription() );
        restaurantResponse.category( restaurant.getCategory() );
        restaurantResponse.deliveryFee( restaurant.getDeliveryFee() );
        restaurantResponse.minimumOrderValue( restaurant.getMinimumOrderValue() );
        restaurantResponse.isOpen( restaurant.getIsOpen() );
        restaurantResponse.ownerId( restaurant.getOwnerId() );
        restaurantResponse.imageUrl( restaurant.getImageUrl() );
        restaurantResponse.createdAt( restaurant.getCreatedAt() );

        return restaurantResponse.build();
    }

    @Override
    public Restaurant toEntity(RestaurantRequest request) {
        if ( request == null ) {
            return null;
        }

        Restaurant restaurant = new Restaurant();

        restaurant.setName( request.getName() );
        restaurant.setDescription( request.getDescription() );
        restaurant.setCategory( request.getCategory() );
        restaurant.setDeliveryFee( request.getDeliveryFee() );
        restaurant.setMinimumOrderValue( request.getMinimumOrderValue() );
        restaurant.setIsOpen( request.getIsOpen() );
        restaurant.setImageUrl( request.getImageUrl() );

        return restaurant;
    }

    @Override
    public void updateEntity(Restaurant restaurant, RestaurantRequest request) {
        if ( request == null ) {
            return;
        }

        restaurant.setName( request.getName() );
        restaurant.setDescription( request.getDescription() );
        restaurant.setCategory( request.getCategory() );
        restaurant.setDeliveryFee( request.getDeliveryFee() );
        restaurant.setMinimumOrderValue( request.getMinimumOrderValue() );
        restaurant.setIsOpen( request.getIsOpen() );
        restaurant.setImageUrl( request.getImageUrl() );
    }
}
