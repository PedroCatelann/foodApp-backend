package com.foodapp.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantResponse {
    private UUID id;
    private String name;
    private String description;
    private String category;
    private BigDecimal deliveryFee;
    private BigDecimal minimumOrderValue;
    private Boolean isOpen;
    private UUID ownerId;
    private String imageUrl;
    private LocalDateTime createdAt;
}

