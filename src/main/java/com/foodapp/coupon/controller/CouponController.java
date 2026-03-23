package com.foodapp.coupon.controller;

import com.foodapp.coupon.dto.CouponRequest;
import com.foodapp.coupon.dto.CouponResponse;
import com.foodapp.coupon.dto.CouponValidationResponse;
import com.foodapp.coupon.service.CouponService;
import com.foodapp.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/coupons")
@RequiredArgsConstructor
public class CouponController {
    
    private final CouponService couponService;
    
    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<CouponValidationResponse>> validate(
            @RequestParam String code,
            @RequestParam BigDecimal orderValue,
            @RequestParam(required = false) UUID restaurantId) {
        CouponValidationResponse response = couponService.validateCoupon(code, orderValue, null, restaurantId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<ApiResponse<List<CouponResponse>>> findByRestaurant(@PathVariable UUID restaurantId) {
        List<CouponResponse> coupons = couponService.findByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiResponse.success(coupons));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CouponResponse>> create(
            @Valid @RequestBody CouponRequest request,
            @RequestParam UUID restaurantId) {
        CouponResponse coupon = couponService.create(request, restaurantId);
        return ResponseEntity.ok(ApiResponse.success("Coupon created successfully", coupon));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CouponResponse>> findById(@PathVariable UUID id) {
        CouponResponse coupon = couponService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(coupon));
    }
}

