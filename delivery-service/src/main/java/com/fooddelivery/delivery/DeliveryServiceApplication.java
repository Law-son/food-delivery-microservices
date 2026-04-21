package com.fooddelivery.delivery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Delivery Service — owns the Delivery bounded context.
 *
 * Responsibilities:
 *  - Consumes OrderPlacedEvent from RabbitMQ → auto-creates delivery record
 *  - Driver assignment (simulated pool) and status transitions
 *  - Publishes DeliveryStatusUpdatedEvent on each status change
 *  - Calls Order Service via Feign for order detail lookups
 *  - Exposes /api/deliveries/**
 *
 * Database: delivery_schema (schema inside the shared Postgres container)
 * Port:     8084
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class DeliveryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeliveryServiceApplication.class, args);
    }
}
