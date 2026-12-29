package com.fooddelivery.delivery_service.controller;

import com.fooddelivery.delivery_service.entity.Delivery;
import com.fooddelivery.delivery_service.service.DeliveryService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping
    public ResponseEntity<Delivery> createDelivery(
            @Valid @RequestBody Delivery delivery) {
        return new ResponseEntity<>(
                deliveryService.createDelivery(delivery),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return deliveryService.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id) {
        return deliveryService.getDeliveryById(id);
    }

    @PutMapping("/{id}")
    public Delivery updateDelivery(
            @PathVariable Long id,
            @Valid @RequestBody Delivery delivery) {
        return deliveryService.updateDelivery(id, delivery);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDelivery(@PathVariable Long id) {
        deliveryService.deleteDelivery(id);
        return ResponseEntity.ok("Delivery deleted successfully");
    }

    @GetMapping("/order/{orderId}")
    public Delivery getDeliveryByOrder(@PathVariable Long orderId) {
        return deliveryService.getDeliveryByOrder(orderId);
    }

    @GetMapping("/person/{deliveryPersonId}")
    public List<Delivery> getDeliveriesByPerson(
            @PathVariable Long deliveryPersonId) {
        return deliveryService.getDeliveriesByPerson(deliveryPersonId);
    }

    @GetMapping("/status/{status}")
    public List<Delivery> getDeliveriesByStatus(
            @PathVariable String status) {
        return deliveryService.getDeliveriesByStatus(status);
    }
}