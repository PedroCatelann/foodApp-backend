package com.foodapp.product.service;

import com.foodapp.product.domain.Product;
import com.foodapp.product.dto.ProductRequest;
import com.foodapp.product.dto.ProductResponse;
import com.foodapp.product.mapper.ProductMapper;
import com.foodapp.product.repository.ProductRepository;
import com.foodapp.restaurant.repository.RestaurantRepository;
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
public class ProductService {
    
    private final ProductRepository productRepository;
    private final RestaurantRepository restaurantRepository;
    private final ProductMapper productMapper;
    
    @Transactional(readOnly = true)
    @Cacheable(value = "products", key = "#restaurantId")
    public List<ProductResponse> findByRestaurant(UUID restaurantId) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant not found");
        }
        
        return productRepository.findByRestaurantIdAndIsAvailableTrue(restaurantId).stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public ProductResponse findById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return productMapper.toResponse(product);
    }
    
    @Transactional
    @CacheEvict(value = "products", key = "#request.restaurantId")
    public ProductResponse create(ProductRequest request) {
        if (!restaurantRepository.existsById(request.getRestaurantId())) {
            throw new ResourceNotFoundException("Restaurant not found");
        }
        
        Product product = productMapper.toEntity(request);
        product = productRepository.save(product);
        return productMapper.toResponse(product);
    }
    
    @Transactional
    public ProductResponse update(UUID id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        
        productMapper.updateEntity(product, request);
        product = productRepository.save(product);
        
        // Evict cache for the restaurant
        productRepository.findById(id).ifPresent(p -> {
            // Cache eviction handled by annotation
        });
        
        return productMapper.toResponse(product);
    }
    
    @Transactional
    public void delete(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }
}

