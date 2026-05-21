package com.api_gateway.Routes;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import java.time.Duration;

// Another method to define the routes using the java based configuration
@Configuration
public class ServiceRouting {
    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("food-service", route -> route.
                        path("/foods/**").
                        filters(f ->
                                f.rewritePath("/foods/?(?<segment>.*)", "/${segment}")
                                        .circuitBreaker(c -> c.setName("circuitBreakerFood")
                                                .setFallbackUri("forward:/circuitBreaker/fallback")
                                        ) // This circuit breaker pattern will be applied on the food-service
                        ).uri("lb://FOOD-SERVICE"))

                // routes for restaurant-service
                .route("restaurant-service", route -> route.
                path("/restaurants/**").
                filters(f ->
                        f.rewritePath("/restaurants/?(?<segment>.*)", "/${segment}")
                                .retry(retryConfig ->
                                    retryConfig.setRetries(3)
                                            .setMethods(HttpMethod.GET)
                                            .setBackoff(Duration.ofMillis(100),
                                                    Duration.ofMillis(800),
                                                    2,
                                                    true)
                                )
                ).
                uri("lb://RESTAURANT-SERVICE"))

                // routes for user-service
                .route("user-service", route -> route.
                        path("/users/**").
                        filters(f ->
                                f.rewritePath("/users/?(?<segment>.*)", "/${segment}")).
                        uri("lb://USER-SERVICE"))
                .build();
    }

}
