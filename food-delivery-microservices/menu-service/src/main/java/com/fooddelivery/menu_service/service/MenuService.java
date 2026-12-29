package com.fooddelivery.menu_service.service;

import com.fooddelivery.menu_service.entity.MenuItem;
import com.fooddelivery.menu_service.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public MenuItem createMenuItem(MenuItem item) {
        return menuRepository.save(item);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuRepository.findAll();
    }

    public MenuItem getMenuItemById(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Menu item not found: " + id));
    }

    public MenuItem updateMenuItem(Long id, MenuItem updatedItem) {
        MenuItem item = getMenuItemById(id);

        item.setName(updatedItem.getName());
        item.setDescription(updatedItem.getDescription());
        item.setPrice(updatedItem.getPrice());
        item.setCategory(updatedItem.getCategory());
        item.setRestaurantId(updatedItem.getRestaurantId());
        item.setAvailable(updatedItem.isAvailable());

        return menuRepository.save(item);
    }

    public void deleteMenuItem(Long id) {
        MenuItem item = getMenuItemById(id);
        menuRepository.delete(item);
    }

    public List<MenuItem> getMenuByRestaurant(Long restaurantId) {
        return menuRepository.findByRestaurantId(restaurantId);
    }

    public List<MenuItem> getMenuByCategory(String category) {
        return menuRepository.findByCategoryIgnoreCase(category);
    }

    public List<MenuItem> getAvailableMenuItems() {
        return menuRepository.findByAvailableTrue();
    }

    public List<MenuItem> getAvailableMenuByRestaurant(Long restaurantId) {
        return menuRepository.findByRestaurantIdAndAvailableTrue(restaurantId);
    }
}