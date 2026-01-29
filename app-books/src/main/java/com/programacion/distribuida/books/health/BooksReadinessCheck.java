package com.programacion.distribuida.books.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

@Readiness
@ApplicationScoped
public class BooksReadinessCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {

        boolean dependencyUp = true; // luego puedes cambiarlo

        if (dependencyUp) {
            return HealthCheckResponse.up("Dependencias de app-books OK");
        } else {
            return HealthCheckResponse.down("Dependencias de app-books CAÍDAS");
        }
    }
}
