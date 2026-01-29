package com.programacion.distribuida.books.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;


/*
* /q/health, /q/health/live, /q/health/ready
* */
@Liveness
@ApplicationScoped
public class BooksLivenessCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.up("app-books vive");
    }
}
