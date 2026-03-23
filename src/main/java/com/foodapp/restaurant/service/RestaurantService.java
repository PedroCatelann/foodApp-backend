package com.foodapp.restaurant.service;

import com.foodapp.restaurant.domain.Restaurant;
import com.foodapp.restaurant.dto.RestaurantRequest;
import com.foodapp.restaurant.dto.RestaurantResponse;
import com.foodapp.restaurant.mapper.RestaurantMapper;
import com.foodapp.restaurant.repository.RestaurantRepository;
import com.foodapp.shared.exception.BusinessException;
import com.foodapp.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurantService {
    
    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;
    
    @Transactional(readOnly = true)
    @Cacheable(value = "restaurants", key = "'all-open'")
    public List<RestaurantResponse> findAllOpen() {
        return restaurantRepository.findByIsOpenTrue().stream()
                .map(restaurantMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    @Cacheable(value = "restaurants", key = "#id")
    public RestaurantResponse findById(UUID id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        return restaurantMapper.toResponse(restaurant);
    }
    
    @Transactional
    @CacheEvict(value = "restaurants", allEntries = true)
    public RestaurantResponse create(RestaurantRequest request, UUID ownerId) {
        Restaurant restaurant = restaurantMapper.toEntity(request);
        restaurant.setOwnerId(ownerId);
        restaurant = restaurantRepository.save(restaurant);
        return restaurantMapper.toResponse(restaurant);
    }
    
    @Transactional
    @CacheEvict(value = "restaurants", allEntries = true)
    public RestaurantResponse update(UUID id, RestaurantRequest request, UUID ownerId) {
        Restaurant restaurant = restaurantRepository.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found or you don't have permission"));
        
        restaurantMapper.updateEntity(restaurant, request);
        restaurant = restaurantRepository.save(restaurant);
        return restaurantMapper.toResponse(restaurant);
    }
    
    @Transactional(readOnly = true)
    public List<RestaurantResponse> findByOwner(UUID ownerId) {
        return restaurantRepository.findByOwnerId(ownerId).stream()
                .map(restaurantMapper::toResponse)
                .collect(Collectors.toList());
    }
}

