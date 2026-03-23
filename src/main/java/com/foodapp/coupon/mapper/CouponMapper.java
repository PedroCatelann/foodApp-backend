package com.foodapp.coupon.mapper;

import com.foodapp.coupon.domain.Coupon;
import com.foodapp.coupon.dto.CouponRequest;
import com.foodapp.coupon.dto.CouponResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CouponMapper {
    CouponResponse toResponse(Coupon coupon);
    Coupon toEntity(CouponRequest request);
}

