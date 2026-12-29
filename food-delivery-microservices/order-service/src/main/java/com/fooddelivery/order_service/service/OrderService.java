
package com.fooddelivery.order_service.service;

import com.fooddelivery.order_service.client.RestaurantClient;
import com.fooddelivery.order_service.entity.Order;
import com.fooddelivery.order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantClient restaurantClient;

    public OrderService(OrderRepository orderRepository,
                        RestaurantClient restaurantClient) {
        this.orderRepository = orderRepository;
        this.restaurantClient = restaurantClient;
    }

    @CircuitBreaker(name = "restaurantService",
                    fallbackMethod = "restaurantFallback")
    public Order createOrder(Order order) {

        Map<String, Object> restaurant =
                restaurantClient.getRestaurantById(order.getRestaurantId());

        if (restaurant == null || restaurant.isEmpty()) {
            throw new RuntimeException("Restaurant not found");
        }

        order.setStatus("PLACED");
        return orderRepository.save(order);
    }

    public Order restaurantFallback(Order order, Throwable exception) {
        throw new RuntimeException(
                "Restaurant Service is currently unavailable. Please try again later.");
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found: " + id));
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order order = getOrderById(id);

        order.setUserId(updatedOrder.getUserId());
        order.setRestaurantId(updatedOrder.getRestaurantId());
        order.setTotalAmount(updatedOrder.getTotalAmount());
        order.setStatus(updatedOrder.getStatus());
        order.setDeliveryAddress(updatedOrder.getDeliveryAddress());

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepository.delete(order);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatusIgnoreCase(status);
    }
}
