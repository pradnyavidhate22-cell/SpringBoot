package com.fooddelivery.delivery_service.service;

import com.fooddelivery.delivery_service.entity.Delivery;
import com.fooddelivery.delivery_service.repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    public Delivery createDelivery(Delivery delivery) {
        delivery.setStatus("ASSIGNED");
        delivery.setAssignedAt(LocalDateTime.now());
        return deliveryRepository.save(delivery);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public Delivery getDeliveryById(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Delivery not found: " + id));
    }

    public Delivery updateDelivery(Long id, Delivery updatedDelivery) {
        Delivery delivery = getDeliveryById(id);

        delivery.setOrderId(updatedDelivery.getOrderId());
        delivery.setDeliveryPersonId(updatedDelivery.getDeliveryPersonId());
        delivery.setDeliveryAddress(updatedDelivery.getDeliveryAddress());
        delivery.setStatus(updatedDelivery.getStatus());

        if ("DELIVERED".equalsIgnoreCase(updatedDelivery.getStatus())) {
            delivery.setDeliveredAt(LocalDateTime.now());
        }

        return deliveryRepository.save(delivery);
    }

    public void deleteDelivery(Long id) {
        Delivery delivery = getDeliveryById(id);
        deliveryRepository.delete(delivery);
    }

    public Delivery getDeliveryByOrder(Long orderId) {
        return deliveryRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Delivery not found for order: " + orderId));
    }

    public List<Delivery> getDeliveriesByPerson(Long deliveryPersonId) {
        return deliveryRepository.findByDeliveryPersonId(deliveryPersonId);
    }

    public List<Delivery> getDeliveriesByStatus(String status) {
        return deliveryRepository.findByStatusIgnoreCase(status);
    }
}