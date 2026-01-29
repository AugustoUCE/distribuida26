package com.programacion.ditribuida.customers.health;

import org.springframework.boot.availability.LivenessState;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomersLivenessHealth implements HealthIndicator {

    @Override
    public Health health() {
        return Health.up()
                .withDetail("app-customers", "vive")
                .build();
    }
}
