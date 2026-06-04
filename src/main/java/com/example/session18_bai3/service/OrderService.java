package com.example.session18_bai3.service;

import com.example.session18_bai3.entity.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Order order);

    List<Order> getMyOrders();

    List<Order> getAllOrders();

    Order updateStatus(Long id, String status);
}