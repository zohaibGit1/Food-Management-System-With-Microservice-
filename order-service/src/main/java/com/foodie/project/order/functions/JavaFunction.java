package com.foodie.project.order.functions;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class JavaFunction {

    // The function name are treated as the endpoints
    @Bean
    public Function<String, String> uppercase() {
        return String::toUpperCase;
    }

    @Bean
    public Supplier<String> str() {
        return () -> "How are u ?";
    }


}
