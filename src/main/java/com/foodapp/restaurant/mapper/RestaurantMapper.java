package com.foodapp.restaurant.mapper;

import com.foodapp.restaurant.domain.Restaurant;
import com.foodapp.restaurant.dto.RestaurantRequest;
import com.foodapp.restaurant.dto.RestaurantResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {
    RestaurantResponse toResponse(Restaurant restaurant);
    Restaurant toEntity(RestaurantRequest request);
    void updateEntity(@MappingTarget Restaurant restaurant, RestaurantRequest request);
}

