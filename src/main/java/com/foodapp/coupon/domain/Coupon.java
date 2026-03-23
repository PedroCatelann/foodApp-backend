package com.foodapp.coupon.domain;

import com.foodapp.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "coupons", indexes = {
    @Index(name = "idx_coupon_code", columnList = "code", unique = true),
    @Index(name = "idx_coupon_restaurant", columnList = "restaurant_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Coupon extends BaseEntity {
    
    @Column(nullable = false, unique = true)
    private String code;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CouponType type;
    
    @Column(name = "discount_value", nullable = false, precision = 10, scale = 2)
    private BigDecimal value;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal minOrderValue;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal maxDiscount;
    
    private LocalDateTime expirationDate;
    
    private Integer usageLimit;
    
    private Integer usagePerUserLimit;
    
    @Column(nullable = false)
    private Boolean isActive = true;
    
    private UUID restaurantId; // null para cupom global
}

