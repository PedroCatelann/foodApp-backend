package com.foodapp.order.mapper;

import com.foodapp.order.domain.Order;
import com.foodapp.order.domain.OrderItem;
import com.foodapp.order.dto.OrderItemResponse;
import com.foodapp.order.dto.OrderResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T15:13:17-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (GraalVM Community)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderResponse toResponse(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderResponse.OrderResponseBuilder orderResponse = OrderResponse.builder();

        orderResponse.items( orderItemListToOrderItemResponseList( order.getItems() ) );
        orderResponse.id( order.getId() );
        orderResponse.userId( order.getUserId() );
        orderResponse.restaurantId( order.getRestaurantId() );
        orderResponse.status( order.getStatus() );
        orderResponse.subtotal( order.getSubtotal() );
        orderResponse.deliveryFee( order.getDeliveryFee() );
        orderResponse.discount( order.getDiscount() );
        orderResponse.total( order.getTotal() );
        orderResponse.couponId( order.getCouponId() );
        orderResponse.createdAt( order.getCreatedAt() );

        return orderResponse.build();
    }

    protected OrderItemResponse orderItemToOrderItemResponse(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        OrderItemResponse.OrderItemResponseBuilder orderItemResponse = OrderItemResponse.builder();

        orderItemResponse.id( orderItem.getId() );
        orderItemResponse.productId( orderItem.getProductId() );
        orderItemResponse.quantity( orderItem.getQuantity() );
        orderItemResponse.unitPrice( orderItem.getUnitPrice() );

        return orderItemResponse.build();
    }

    protected List<OrderItemResponse> orderItemListToOrderItemResponseList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemResponse> list1 = new ArrayList<OrderItemResponse>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( orderItemToOrderItemResponse( orderItem ) );
        }

        return list1;
    }
}
