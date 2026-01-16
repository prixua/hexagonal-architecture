package com.example.hexagonal.infrastructure.adapter.out.persistence.mariadb;

import com.example.hexagonal.application.port.out.OrderRepositoryPort;
import com.example.hexagonal.domain.model.Order;
import com.example.hexagonal.domain.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * MariaDB Repository Adapter - Output Adapter
 * Implements the repository port using MariaDB/JPA
 */
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.database.type", havingValue = "mariadb")
public class OrderMariaDbAdapter implements OrderRepositoryPort {
    
    private final OrderJpaRepository jpaRepository;

    @Override
    public Order save(Order order) {
        OrderJpaEntity entity = toEntity(order);
        OrderJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Order> findById(String id) {
        try {
            Long longId = Long.parseLong(id);
            return jpaRepository.findById(longId).map(this::toDomain);
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Order> findByOrderNum(String orderNum) {
        return jpaRepository.findByOrderNum(orderNum).map(this::toDomain);
    }

    private OrderJpaEntity toEntity(Order order) {
        return OrderJpaEntity.builder()
                .id(order.getId() != null ? Long.parseLong(order.getId()) : null)
                .orderNum(order.getOrderNum())
                .value(order.getValue())
                .createdAt(order.getCreatedAt())
                .status(order.getStatus() != null ? 
                        OrderJpaEntity.OrderStatusJpa.valueOf(order.getStatus().name()) : null)
                .build();
    }

    private Order toDomain(OrderJpaEntity entity) {
        return Order.builder()
                .id(entity.getId() != null ? entity.getId().toString() : null)
                .orderNum(entity.getOrderNum())
                .value(entity.getValue())
                .createdAt(entity.getCreatedAt())
                .status(entity.getStatus() != null ? 
                        OrderStatus.valueOf(entity.getStatus().name()) : null)
                .build();
    }
}
