package com.foodapp.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RestaurantRequest {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    private String description;
    
    private String category;
    
    @NotNull(message = "Delivery fee is required")
    @PositiveOrZero(message = "Delivery fee must be positive or zero")
    private BigDecimal deliveryFee;
    
    @NotNull(message = "Minimum order value is required")
    @PositiveOrZero(message = "Minimum order value must be positive or zero")
    private BigDecimal minimumOrderValue;
    
    private Boolean isOpen = true;
    
    private String imageUrl;
}

