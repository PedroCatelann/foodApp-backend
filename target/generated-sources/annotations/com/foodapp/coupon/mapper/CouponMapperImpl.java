package com.foodapp.coupon.mapper;

import com.foodapp.coupon.domain.Coupon;
import com.foodapp.coupon.dto.CouponRequest;
import com.foodapp.coupon.dto.CouponResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T15:13:17-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (GraalVM Community)"
)
@Component
public class CouponMapperImpl implements CouponMapper {

    @Override
    public CouponResponse toResponse(Coupon coupon) {
        if ( coupon == null ) {
            return null;
        }

        CouponResponse.CouponResponseBuilder couponResponse = CouponResponse.builder();

        couponResponse.id( coupon.getId() );
        couponResponse.code( coupon.getCode() );
        couponResponse.type( coupon.getType() );
        couponResponse.value( coupon.getValue() );
        couponResponse.minOrderValue( coupon.getMinOrderValue() );
        couponResponse.maxDiscount( coupon.getMaxDiscount() );
        couponResponse.expirationDate( coupon.getExpirationDate() );
        couponResponse.usageLimit( coupon.getUsageLimit() );
        couponResponse.usagePerUserLimit( coupon.getUsagePerUserLimit() );
        couponResponse.isActive( coupon.getIsActive() );
        couponResponse.restaurantId( coupon.getRestaurantId() );
        couponResponse.createdAt( coupon.getCreatedAt() );

        return couponResponse.build();
    }

    @Override
    public Coupon toEntity(CouponRequest request) {
        if ( request == null ) {
            return null;
        }

        Coupon coupon = new Coupon();

        coupon.setCode( request.getCode() );
        coupon.setType( request.getType() );
        coupon.setValue( request.getValue() );
        coupon.setMinOrderValue( request.getMinOrderValue() );
        coupon.setMaxDiscount( request.getMaxDiscount() );
        coupon.setExpirationDate( request.getExpirationDate() );
        coupon.setUsageLimit( request.getUsageLimit() );
        coupon.setUsagePerUserLimit( request.getUsagePerUserLimit() );
        coupon.setIsActive( request.getIsActive() );

        return coupon;
    }
}
