package com.foodapp.coupon.dto;

import com.foodapp.coupon.domain.CouponType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CouponRequest {
    
    @NotBlank(message = "Code is required")
    private String code;
    
    @NotNull(message = "Type is required")
    private CouponType type;
    
    @NotNull(message = "Value is required")
    @PositiveOrZero(message = "Value must be positive or zero")
    private BigDecimal value;
    
    private BigDecimal minOrderValue;
    
    private BigDecimal maxDiscount;
    
    private LocalDateTime expirationDate;
    
    private Integer usageLimit;
    
    private Integer usagePerUserLimit;
    
    private Boolean isActive = true;
}

