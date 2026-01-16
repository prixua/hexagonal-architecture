package com.example.hexagonal.infrastructure.adapter.out.persistence.mongodb;

import com.example.hexagonal.application.port.out.OrderRepositoryPort;
import com.example.hexagonal.domain.model.Order;
import com.example.hexagonal.domain.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * MongoDB Repository Adapter - Output Adapter
 * Implements the repository port using MongoDB
 */
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.database.type", havingValue = "mongodb")
public class OrderMongoAdapter implements OrderRepositoryPort {
    
    private final OrderMongoRepository mongoRepository;

    @Override
    public Order save(Order order) {
        OrderMongoEntity entity = toEntity(order);
        OrderMongoEntity saved = mongoRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Order> findById(String id) {
        return mongoRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Order> findByOrderNum(String orderNum) {
        return mongoRepository.findByOrderNum(orderNum).map(this::toDomain);
    }

    private OrderMongoEntity toEntity(Order order) {
        return OrderMongoEntity.builder()
                .id(order.getId())
                .orderNum(order.getOrderNum())
                .value(order.getValue())
                .createdAt(order.getCreatedAt())
                .status(order.getStatus() != null ? order.getStatus().name() : null)
                .build();
    }

    private Order toDomain(OrderMongoEntity entity) {
        return Order.builder()
                .id(entity.getId())
                .orderNum(entity.getOrderNum())
                .value(entity.getValue())
                .createdAt(entity.getCreatedAt())
                .status(entity.getStatus() != null ? OrderStatus.valueOf(entity.getStatus()) : null)
                .build();
    }
}
