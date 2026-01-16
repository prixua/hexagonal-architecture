package com.example.hexagonal.infrastructure.adapter.out.persistence.mongodb;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * MongoDB Entity - Persistence Model
 */
@Document(collection = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderMongoEntity {
    
    @Id
    private String id;
    private String orderNum;
    private BigDecimal value;
    private LocalDateTime createdAt;
    private String status;
}
