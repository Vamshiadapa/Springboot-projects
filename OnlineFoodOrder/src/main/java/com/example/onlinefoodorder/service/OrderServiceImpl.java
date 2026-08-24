package com.example.foodorder.service;

import com.example.foodorder.exception.ResourceNotFoundException;
import com.example.foodorder.model.Order;
import com.example.foodorder.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @Override
    public Order createOrder(Order order) {
        order.setOrderId(null); // ignore any client-supplied id
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(Long id, Order order) {
        Order existing = getOrderById(id);

        existing.setCustomerName(order.getCustomerName());
        existing.setFoodItem(order.getFoodItem());
        existing.setQuantity(order.getQuantity());
        existing.setPrice(order.getPrice());

        return orderRepository.save(existing);
    }

    @Override
    public Order partialUpdateOrder(Long id, Map<String, Object> updates) {
        Order existing = getOrderById(id);

        updates.forEach((field, value) -> {
            switch (field) {
                case "customerName" -> existing.setCustomerName((String) value);
                case "foodItem" -> existing.setFoodItem((String) value);
                case "quantity" -> existing.setQuantity(((Number) value).intValue());
                case "price" -> existing.setPrice(new BigDecimal(value.toString()));
                default -> throw new IllegalArgumentException("Unknown or non-editable field: " + field);
            }
        });

        return orderRepository.save(existing);
    }

    @Override
    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        orderRepository.delete(existing);
    }
}