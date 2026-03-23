package com.foodapp.restaurant.domain;

import com.foodapp.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "restaurants", indexes = {
    @Index(name = "idx_restaurant_owner", columnList = "owner_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant extends BaseEntity {
    
    @Column(nullable = false)
    private String name;
    
    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;
    
    private String category;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal deliveryFee = BigDecimal.ZERO;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal minimumOrderValue = BigDecimal.ZERO;
    
    @Column(nullable = false)
    private Boolean isOpen = true;
    
    @Column(nullable = false)
    private UUID ownerId;
    
    private String imageUrl;
}

