package com.foodapp.restaurant.repository;

import com.foodapp.restaurant.domain.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, UUID> {
    List<Restaurant> findByIsOpenTrue();
    Optional<Restaurant> findByIdAndOwnerId(UUID id, UUID ownerId);
    List<Restaurant> findByOwnerId(UUID ownerId);
}

