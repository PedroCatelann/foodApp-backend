package com.foodapp.product.repository;

import com.foodapp.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByRestaurantIdAndIsAvailableTrue(UUID restaurantId);
    List<Product> findByRestaurantId(UUID restaurantId);
}

