package com.foodapp.coupon.service;

import com.foodapp.coupon.domain.Coupon;
import com.foodapp.coupon.domain.CouponType;
import com.foodapp.coupon.domain.CouponUsage;
import com.foodapp.coupon.dto.CouponRequest;
import com.foodapp.coupon.dto.CouponResponse;
import com.foodapp.coupon.dto.CouponValidationResponse;
import com.foodapp.coupon.mapper.CouponMapper;
import com.foodapp.coupon.repository.CouponRepository;
import com.foodapp.coupon.repository.CouponUsageRepository;
import com.foodapp.shared.exception.BusinessException;
import com.foodapp.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CouponService {
    
    private final CouponRepository couponRepository;
    private final CouponUsageRepository couponUsageRepository;
    private final CouponMapper couponMapper;
    
    @Transactional(readOnly = true)
    public CouponValidationResponse validateCoupon(String code, BigDecimal orderValue, UUID userId, UUID restaurantId) {
        Coupon coupon = couponRepository.findByCode(code.toUpperCase())
                .orElseThrow(() -> new BusinessException("Coupon not found"));
        
        // Validar se está ativo
        if (!coupon.getIsActive()) {
            throw new BusinessException("Coupon is not active");
        }
        
        // Validar expiração
        if (coupon.getExpirationDate() != null && coupon.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException("Coupon has expired");
        }
        
        // Validar valor mínimo
        if (coupon.getMinOrderValue() != null && orderValue.compareTo(coupon.getMinOrderValue()) < 0) {
            throw new BusinessException("Order value is below minimum required");
        }
        
        // Validar limite global
        if (coupon.getUsageLimit() != null) {
            long usageCount = couponUsageRepository.countByCouponId(coupon.getId());
            if (usageCount >= coupon.getUsageLimit()) {
                throw new BusinessException("Coupon usage limit reached");
            }
        }
        
        // Validar limite por usuário
        if (coupon.getUsagePerUserLimit() != null && userId != null) {
            long userUsageCount = couponUsageRepository.countByCouponIdAndUserId(coupon.getId(), userId);
            if (userUsageCount >= coupon.getUsagePerUserLimit()) {
                throw new BusinessException("You have reached the usage limit for this coupon");
            }
        }
        
        // Validar restaurante (se cupom é específico de restaurante)
        if (coupon.getRestaurantId() != null && !coupon.getRestaurantId().equals(restaurantId)) {
            throw new BusinessException("This coupon is not valid for this restaurant");
        }
        
        // Calcular desconto
        BigDecimal discount = calculateDiscount(coupon, orderValue);
        
        return CouponValidationResponse.builder()
                .valid(true)
                .couponId(coupon.getId())
                .code(coupon.getCode())
                .discount(discount)
                .build();
    }
    
    @Transactional
    public void useCoupon(UUID couponId, UUID userId, UUID orderId) {
        CouponUsage usage = new CouponUsage();
        usage.setCouponId(couponId);
        usage.setUserId(userId);
        usage.setOrderId(orderId);
        usage.setUsedAt(LocalDateTime.now());
        couponUsageRepository.save(usage);
    }
    
    private BigDecimal calculateDiscount(Coupon coupon, BigDecimal orderValue) {
        BigDecimal discount = BigDecimal.ZERO;
        
        switch (coupon.getType()) {
            case PERCENTAGE:
                discount = orderValue.multiply(coupon.getValue()).divide(BigDecimal.valueOf(100));
                if (coupon.getMaxDiscount() != null && discount.compareTo(coupon.getMaxDiscount()) > 0) {
                    discount = coupon.getMaxDiscount();
                }
                break;
            case FIXED:
                discount = coupon.getValue();
                if (discount.compareTo(orderValue) > 0) {
                    discount = orderValue;
                }
                break;
            case FREE_DELIVERY:
                // O desconto será aplicado na taxa de entrega
                discount = BigDecimal.ZERO;
                break;
        }
        
        return discount;
    }
    
    @Transactional(readOnly = true)
    public List<CouponResponse> findByRestaurant(UUID restaurantId) {
        return couponRepository.findAll().stream()
                .filter(c -> c.getRestaurantId() == null || c.getRestaurantId().equals(restaurantId))
                .map(couponMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public CouponResponse create(CouponRequest request, UUID restaurantId) {
        if (couponRepository.findByCode(request.getCode().toUpperCase()).isPresent()) {
            throw new BusinessException("Coupon code already exists");
        }
        
        Coupon coupon = couponMapper.toEntity(request);
        coupon.setCode(coupon.getCode().toUpperCase());
        coupon.setRestaurantId(restaurantId);
        coupon = couponRepository.save(coupon);
        
        return couponMapper.toResponse(coupon);
    }
    
    @Transactional(readOnly = true)
    public CouponResponse findById(UUID id) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon not found"));
        return couponMapper.toResponse(coupon);
    }
}

