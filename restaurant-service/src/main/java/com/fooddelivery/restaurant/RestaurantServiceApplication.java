package com.fooddelivery.restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Restaurant Service — owns the Restaurant bounded context.
 *
 * Responsibilities:
 *  - Restaurant CRUD (create, search by city/cuisine, get by id)
 *  - Menu item management (add, update, toggle availability)
 *  - Validates restaurant ownership via CustomerClient (Feign → customer-service)
 *  - Exposes /api/restaurants/**
 *
 * Database: restaurant_schema (schema inside the shared Postgres container)
 * Port:     8082
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class RestaurantServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantServiceApplication.class, args);
    }
}
