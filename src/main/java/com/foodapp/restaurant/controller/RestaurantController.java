package com.foodapp.restaurant.controller;

import com.foodapp.restaurant.dto.RestaurantRequest;
import com.foodapp.restaurant.dto.RestaurantResponse;
import com.foodapp.restaurant.service.RestaurantService;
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
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {
    
    private final RestaurantService restaurantService;
    private final SecurityUtil securityUtil;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<RestaurantResponse>>> findAllOpen() {
        List<RestaurantResponse> restaurants = restaurantService.findAllOpen();
        return ResponseEntity.ok(ApiResponse.success(restaurants));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RestaurantResponse>> findById(@PathVariable UUID id) {
        RestaurantResponse restaurant = restaurantService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(restaurant));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RestaurantResponse>> create(@Valid @RequestBody RestaurantRequest request) {
        UUID ownerId = securityUtil.getCurrentUserId();
        RestaurantResponse restaurant = restaurantService.create(request, ownerId);
        return ResponseEntity.ok(ApiResponse.success("Restaurant created successfully", restaurant));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RestaurantResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody RestaurantRequest request) {
        UUID ownerId = securityUtil.getCurrentUserId();
        RestaurantResponse restaurant = restaurantService.update(id, request, ownerId);
        return ResponseEntity.ok(ApiResponse.success("Restaurant updated successfully", restaurant));
    }
    
    @GetMapping("/my-restaurants")
    @PreAuthorize("hasRole('RESTAURANT_OWNER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<RestaurantResponse>>> findMyRestaurants() {
        UUID ownerId = securityUtil.getCurrentUserId();
        List<RestaurantResponse> restaurants = restaurantService.findByOwner(ownerId);
        return ResponseEntity.ok(ApiResponse.success(restaurants));
    }
}

