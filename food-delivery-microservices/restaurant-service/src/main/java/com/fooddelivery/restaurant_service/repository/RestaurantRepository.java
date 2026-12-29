package com.fooddelivery.restaurant_service.repository;

import com.fooddelivery.restaurant_service.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByCuisineIgnoreCase(String cuisine);

    List<Restaurant> findByActiveTrue();
}