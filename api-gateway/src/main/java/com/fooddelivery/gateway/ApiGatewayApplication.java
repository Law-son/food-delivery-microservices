package com.fooddelivery.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway — single front door for all client traffic.
 *
 * Built on Spring Cloud Gateway (WebFlux / reactive).
 *
 * Routes:
 *   /api/customers/**   → lb://customer-service
 *   /api/auth/**        → lb://customer-service
 *   /api/restaurants/** → lb://restaurant-service
 *   /api/orders/**      → lb://order-service
 *   /api/deliveries/**  → lb://delivery-service
 *
 * Cross-cutting concerns applied here:
 *   - JWT validation global filter (jjwt)
 *   - Rate limiting on POST /api/orders (Bucket4j in-memory)
 *   - CORS for future frontend
 *   - Propagates X-Authenticated-User header to downstream services
 *
 * Port: 8080
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
