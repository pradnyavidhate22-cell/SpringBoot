package com.fooddelivery.menu_service.controller;

import com.fooddelivery.menu_service.entity.MenuItem;
import com.fooddelivery.menu_service.service.MenuService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public ResponseEntity<MenuItem> createMenuItem(
            @Valid @RequestBody MenuItem item) {
        return new ResponseEntity<>(
                menuService.createMenuItem(item),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuService.getAllMenuItems();
    }

    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        return menuService.getMenuItemById(id);
    }

    @PutMapping("/{id}")
    public MenuItem updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItem item) {
        return menuService.updateMenuItem(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenuItem(@PathVariable Long id) {
        menuService.deleteMenuItem(id);
        return ResponseEntity.ok("Menu item deleted successfully");
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<MenuItem> getMenuByRestaurant(
            @PathVariable Long restaurantId) {
        return menuService.getMenuByRestaurant(restaurantId);
    }

    @GetMapping("/category/{category}")
    public List<MenuItem> getMenuByCategory(
            @PathVariable String category) {
        return menuService.getMenuByCategory(category);
    }

    @GetMapping("/available")
    public List<MenuItem> getAvailableMenuItems() {
        return menuService.getAvailableMenuItems();
    }

    @GetMapping("/restaurant/{restaurantId}/available")
    public List<MenuItem> getAvailableMenuByRestaurant(
            @PathVariable Long restaurantId) {
        return menuService.getAvailableMenuByRestaurant(restaurantId);
    }
}