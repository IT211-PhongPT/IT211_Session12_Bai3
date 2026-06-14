package com.example.it211_session12_bai3.service;

import com.example.it211_session12_bai3.model.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 999.99));

        List<Order> result = orderService.getAllOrders();

        assertFalse(result.isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order added = orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 999.99));

        Order result = orderService.getOrderById(added.getId());

        assertEquals(added.getId(), result.getId());
        assertEquals("Alice", result.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order order = new Order(null, "Bob", "Phone", 2, 500.0);

        Order result = orderService.addOrder(order);

        assertNotNull(result.getId());
        assertEquals("Bob", result.getCustomerName());
    }

    @Test
    void updateOrder_Success() {
        Order added = orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 999.99));
        Order updateData = new Order(null, "Alice Updated", "Laptop Pro", 2, 1299.99);

        Order result = orderService.updateOrder(added.getId(), updateData);

        assertEquals("Alice Updated", result.getCustomerName());
        assertEquals("Laptop Pro", result.getProduct());
        assertEquals(2, result.getQuantity());
        assertEquals(1299.99, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        orderService.addOrder(new Order(null, "Alice", "Laptop", 1, 999.99));
        Order second = orderService.addOrder(new Order(null, "Bob", "Phone", 2, 500.0));
        int sizeBefore = orderService.getAllOrders().size();

        orderService.deleteOrder(second.getId());

        assertEquals(sizeBefore - 1, orderService.getAllOrders().size());
    }
}
