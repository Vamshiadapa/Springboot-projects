package com.example.foodorder.service;

import com.example.foodorder.model.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    Order createOrder(Order order);

    Order updateOrder(Long id, Order order);

    Order partialUpdateOrder(Long id, Map<String, Object> updates);

    void deleteOrder(Long id);
}