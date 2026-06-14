package com.example.it211_session12_bai3.service;

import com.example.it211_session12_bai3.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    public Order addOrder(Order order) {
        order.setId(idCounter.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order existing = getOrderById(id);
        existing.setCustomerName(updatedOrder.getCustomerName());
        existing.setProduct(updatedOrder.getProduct());
        existing.setQuantity(updatedOrder.getQuantity());
        existing.setTotalAmount(updatedOrder.getTotalAmount());
        return existing;
    }

    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        orders.remove(existing);
    }
}
