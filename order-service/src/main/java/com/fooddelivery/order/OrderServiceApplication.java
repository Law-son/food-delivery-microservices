package com.fooddelivery.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Order Service — owns the Order bounded context.
 *
 * Responsibilities:
 *  - Order placement and lifecycle management (PLACED → DELIVERED / CANCELLED)
 *  - Cross-service calls via Feign:
 *      CustomerClient  → validates customer existence + fetches delivery address
 *      RestaurantClient → validates restaurant active state + fetches menu item prices
 *  - Publishes OrderPlacedEvent and OrderCancelledEvent to RabbitMQ
 *  - Exposes /api/orders/**
 *
 * Database: order_schema (schema inside the shared Postgres container)
 * Port:     8083
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
