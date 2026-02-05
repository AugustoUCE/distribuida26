package com.programacion.ditribuida.customers.health;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;



/*
* /actuator/health
    /actuator/health/liveness
/actuator/health/readiness

* */
@Component
public class CustomersReadinessHealth implements HealthIndicator {

    @Override
    public Health health() {

        boolean dbOk = true; // simula dependencia

        if (dbOk) {
            return Health.up()
                    .withDetail("database", "OK")
                    .build();
        }

        return Health.down()
                .withDetail("database", "ERROR")
                .build();
    }
}
