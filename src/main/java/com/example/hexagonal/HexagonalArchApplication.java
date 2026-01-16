package com.example.hexagonal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Configuration;

/**
 * Main Application Entry Point
 */
@SpringBootApplication
public class HexagonalArchApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(HexagonalArchApplication.class, args);
    }

    /**
     * Exclude MongoDB when using MariaDB
     */
    @Configuration
    @ConditionalOnProperty(name = "app.database.type", havingValue = "mariadb")
    @SpringBootApplication(exclude = {
        MongoAutoConfiguration.class,
        MongoDataAutoConfiguration.class
    })
    static class MariaDbConfig {}

    /**
     * Exclude JPA/DataSource when using MongoDB
     */
    @Configuration
    @ConditionalOnProperty(name = "app.database.type", havingValue = "mongodb")
    @SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class
    })
    static class MongoDbConfig {}
}
