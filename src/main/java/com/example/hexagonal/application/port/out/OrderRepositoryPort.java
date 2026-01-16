package com.example.hexagonal.application.port.out;

import com.example.hexagonal.domain.model.Order;

import java.util.Optional;

/**
 * Output Port - Repository Interface
 * Defines the contract for persisting orders
 */
public interface OrderRepositoryPort {
    Order save(Order order);
    
    Optional<Order> findById(String id);
    
    Optional<Order> findByOrderNum(String orderNum);
}
