package com.gtg.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("login-service", r -> r.path("/api/access/**")
                        .uri("http://localhost:8083"))
                .route("processes-service", r -> r.path("/processes/**")
                        .uri("http://localhost:8082"))
                .route("reports-service", r -> r.path("/reportes/**")
                        .uri("http://localhost:8084"))
                .build();
    }
}
