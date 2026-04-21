package com.fooddelivery.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Customer Service — owns the Customer bounded context.
 *
 * Responsibilities:
 *  - Customer registration and authentication (JWT issuance)
 *  - Profile management (read, update)
 *  - Exposes /api/auth/** (public) and /api/customers/** (authenticated)
 *
 * Database: customer_schema (schema inside the shared Postgres container)
 * Port:     8081
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
}
