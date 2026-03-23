package com.foodapp.order.mapper;

import com.foodapp.order.domain.Order;
import com.foodapp.order.dto.OrderResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "items", source = "items")
    OrderResponse toResponse(Order order);
}

