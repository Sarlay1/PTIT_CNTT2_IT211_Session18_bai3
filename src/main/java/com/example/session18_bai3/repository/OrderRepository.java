package com.example.session18_bai3.repository;

import com.example.session18_bai3.entity.Order;
import com.example.session18_bai3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}