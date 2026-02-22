package com.cfs.Api_Gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route for Notification Service
                .route("notification-service-route", r -> r
                        .path("/notification/**")
                        .uri("lb://notification-service"))

                // Route for Product Service
                .route("product-service-route", r -> r
                        .path("/place/**")
                        .uri("lb://product-service"))

                .build();
    }
}

