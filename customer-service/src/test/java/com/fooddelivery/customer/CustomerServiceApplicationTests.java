package com.fooddelivery.customer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Smoke test — verifies the Spring application context loads without errors.
 * Full integration tests (with Testcontainers) will be added in Section 10.
 */
@SpringBootTest
@ActiveProfiles("test")
class CustomerServiceApplicationTests {

    @Test
    void contextLoads() {
        // If Spring context fails to start, this test will fail with a
        // clear ApplicationContextException — no assertions needed.
    }
}
