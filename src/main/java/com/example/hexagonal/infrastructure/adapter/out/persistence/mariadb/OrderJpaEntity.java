package com.example.hexagonal.infrastructure.adapter.out.persistence.mariadb;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * MariaDB/JPA Entity - Persistence Model
 */
@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderJpaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String orderNum;
    
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal value;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatusJpa status;
    
    public enum OrderStatusJpa {
        CREATED,
        PROCESSING,
        COMPLETED,
        CANCELLED
    }
}
