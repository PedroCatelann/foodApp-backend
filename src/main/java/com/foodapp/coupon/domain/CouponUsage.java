package com.foodapp.coupon.domain;

import com.foodapp.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "coupon_usages", indexes = {
    @Index(name = "idx_coupon_usage_coupon", columnList = "couponId"),
    @Index(name = "idx_coupon_usage_user", columnList = "userId")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CouponUsage extends BaseEntity {
    
    @Column(nullable = false)
    private UUID couponId;
    
    @Column(nullable = false)
    private UUID userId;
    
    @Column(nullable = false)
    private UUID orderId;
    
    @Column(nullable = false)
    private LocalDateTime usedAt;
}

