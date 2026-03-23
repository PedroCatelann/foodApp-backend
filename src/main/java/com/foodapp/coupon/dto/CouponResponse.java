package com.foodapp.coupon.dto;

import com.foodapp.coupon.domain.CouponType;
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
public class CouponResponse {
    private UUID id;
    private String code;
    private CouponType type;
    private BigDecimal value;
    private BigDecimal minOrderValue;
    private BigDecimal maxDiscount;
    private LocalDateTime expirationDate;
    private Integer usageLimit;
    private Integer usagePerUserLimit;
    private Boolean isActive;
    private UUID restaurantId;
    private LocalDateTime createdAt;
}

