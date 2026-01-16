package com.example.hexagonal.infrastructure.adapter.out.persistence.mongodb;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data MongoDB Repository
 */
@Repository
@ConditionalOnProperty(name = "app.database.type", havingValue = "mongodb")
public interface OrderMongoRepository extends MongoRepository<OrderMongoEntity, String> {
    Optional<OrderMongoEntity> findByOrderNum(String orderNum);
}
