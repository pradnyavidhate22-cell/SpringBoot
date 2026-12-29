package com.fooddelivery.menu_service.repository;

import com.fooddelivery.menu_service.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByRestaurantId(Long restaurantId);

    List<MenuItem> findByCategoryIgnoreCase(String category);

    List<MenuItem> findByAvailableTrue();

    List<MenuItem> findByRestaurantIdAndAvailableTrue(Long restaurantId);
}