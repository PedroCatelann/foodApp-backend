package com.foodapp.order.controller;

import com.foodapp.order.domain.OrderStatus;
import com.foodapp.order.dto.CreateOrderRequest;
import com.foodapp.order.dto.OrderResponse;
import com.foodapp.order.service.OrderService;
import com.foodapp.shared.dto.ApiResponse;
import com.foodapp.shared.util.SecurityUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    private final SecurityUtil securityUtil;
    
    @PostMapping
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<ApiResponse<OrderResponse>> create(@Valid @RequestBody CreateOrderRequest request) {
        UUID userId = securityUtil.getCurrentUserId();
        OrderResponse order = orderService.create(request, userId);
        return ResponseEntity.ok(ApiResponse.success("Order created successfully", order));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> findById(@PathVariable UUID id) {
        OrderResponse order = orderService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(order));
    }
    
    @GetMapping("/my-orders")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> findMyOrders() {
        UUID userId = securityUtil.getCurrentUserId();
        List<OrderResponse> orders = orderService.findByUser(userId);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> findByRestaurant(@PathVariable UUID restaurantId) {
        List<OrderResponse> orders = orderService.findByRestaurant(restaurantId);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }
    
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(
            @PathVariable UUID id,
            @RequestParam OrderStatus status) {
        UUID userId = securityUtil.getCurrentUserId();
        OrderResponse order = orderService.updateStatus(id, status, userId);
        return ResponseEntity.ok(ApiResponse.success("Order status updated", order));
    }
}

