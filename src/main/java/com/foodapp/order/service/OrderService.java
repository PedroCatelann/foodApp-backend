package com.foodapp.order.service;

import com.foodapp.coupon.service.CouponService;
import com.foodapp.order.domain.Order;
import com.foodapp.order.domain.OrderItem;
import com.foodapp.order.domain.OrderStatus;
import com.foodapp.order.dto.CreateOrderRequest;
import com.foodapp.order.dto.OrderResponse;
import com.foodapp.order.mapper.OrderMapper;
import com.foodapp.order.repository.OrderRepository;
import com.foodapp.product.domain.Product;
import com.foodapp.product.repository.ProductRepository;
import com.foodapp.restaurant.domain.Restaurant;
import com.foodapp.restaurant.repository.RestaurantRepository;
import com.foodapp.shared.exception.BusinessException;
import com.foodapp.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final RestaurantRepository restaurantRepository;
    private final CouponService couponService;
    private final OrderMapper orderMapper;
    
    @Transactional
    public OrderResponse create(CreateOrderRequest request, UUID userId) {
        // Validar restaurante
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        
        if (!restaurant.getIsOpen()) {
            throw new BusinessException("Restaurant is currently closed");
        }
        
        // Criar pedido
        Order order = new Order();
        order.setUserId(userId);
        order.setRestaurantId(request.getRestaurantId());
        order.setStatus(OrderStatus.CREATED);
        
        // Calcular subtotal recalculando no servidor
        BigDecimal subtotal = BigDecimal.ZERO;
        for (var itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + itemRequest.getProductId()));
            
            if (!product.getIsAvailable()) {
                throw new BusinessException("Product is not available: " + product.getName());
            }
            
            if (!product.getRestaurantId().equals(request.getRestaurantId())) {
                throw new BusinessException("Product does not belong to this restaurant");
            }
            
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            subtotal = subtotal.add(itemTotal);
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProductId(product.getId());
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            order.getItems().add(orderItem);
        }
        
        order.setSubtotal(subtotal);
        order.setDeliveryFee(restaurant.getDeliveryFee());
        
        // Validar valor mínimo
        BigDecimal orderValue = subtotal;
        if (orderValue.compareTo(restaurant.getMinimumOrderValue()) < 0) {
            throw new BusinessException("Order value is below minimum required: " + restaurant.getMinimumOrderValue());
        }
        
        // Aplicar cupom se fornecido
        BigDecimal discount = BigDecimal.ZERO;
        boolean isFreeDeliveryCoupon = false;
        if (request.getCouponCode() != null && !request.getCouponCode().isEmpty()) {
            try {
                var couponValidation = couponService.validateCoupon(
                        request.getCouponCode(),
                        subtotal,
                        userId,
                        request.getRestaurantId()
                );
                
                discount = couponValidation.getDiscount();
                order.setCouponId(couponValidation.getCouponId());
                
                // Se o desconto for zero, pode ser cupom de frete grátis
                // Nesse caso, aplicar desconto na taxa de entrega
                if (discount.equals(BigDecimal.ZERO)) {
                    isFreeDeliveryCoupon = true;
                    order.setDeliveryFee(BigDecimal.ZERO);
                }
            } catch (Exception e) {
                throw new BusinessException("Invalid coupon: " + e.getMessage());
            }
        }
        
        order.setDiscount(discount);
        
        // Calcular total
        BigDecimal total = subtotal.add(order.getDeliveryFee()).subtract(discount);
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        order.setTotal(total);
        
        // Salvar pedido
        order = orderRepository.save(order);
        
        // Registrar uso do cupom
        if (order.getCouponId() != null) {
            couponService.useCoupon(order.getCouponId(), userId, order.getId());
        }
        
        return orderMapper.toResponse(order);
    }
    
    @Transactional(readOnly = true)
    public OrderResponse findById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return orderMapper.toResponse(order);
    }
    
    @Transactional(readOnly = true)
    public List<OrderResponse> findByUser(UUID userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<OrderResponse> findByRestaurant(UUID restaurantId) {
        return orderRepository.findByRestaurantIdOrderByCreatedAtDesc(restaurantId).stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public OrderResponse updateStatus(UUID id, OrderStatus status, UUID userId) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        
        // Verificar se o usuário é dono do restaurante do pedido
        Restaurant restaurant = restaurantRepository.findById(order.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        
        if (!restaurant.getOwnerId().equals(userId)) {
            throw new BusinessException("You don't have permission to update this order");
        }
        
        order.setStatus(status);
        order = orderRepository.save(order);
        
        return orderMapper.toResponse(order);
    }
}

