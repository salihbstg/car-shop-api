package com.bastug.apigateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Value("${services.auth.url}")
    private String authServiceUrl;
    @Value("${services.car.url}")
    private String carServiceUrl;
    @Value("${services.customer.url}")
    private String customerServiceUrl;
    @Value("${services.media.url}")
    private String mediaServiceUrl;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-openapi",
                        r -> r.path("/auth/v3/api-docs")
                                .filters(f -> f.setPath("/v3/api-docs"))
                                .uri(authServiceUrl))
                .route("cars-openapi",
                        r -> r.path("/cars/v3/api-docs")
                                .filters(f -> f.setPath("/v3/api-docs"))
                                .uri(carServiceUrl))
                .route("customer-openapi",
                        r -> r.path("/customers/v3/api-docs")
                                .filters(f -> f.setPath("/v3/api-docs"))
                                .uri(customerServiceUrl))
                .route("media-openapi",
                        r -> r.path("/media/v3/api-docs")
                                .filters(f -> f.setPath("/v3/api-docs"))
                                .uri(mediaServiceUrl))
                .route("auth-service",
                        r -> r.path("/auth/**")
                                .uri(authServiceUrl))
                .route("car-service",
                        r -> r.path("/api/v1/cars/**")
                                .uri(carServiceUrl))
                .route("customer-service",
                        r->r.path("/api/v1/customers/**")
                        .uri(customerServiceUrl)
                )
                .route("media-service",
                        r->r.path("/api/media/**")
                                .uri(mediaServiceUrl)
                )

                .build();
    }
}
