package com.api_gateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @RequestMapping("/circuitBreaker/fallback")
    public Mono<String> circuitBeakerFallBack() {
        return Mono.just("Service is down now..!!");
    }
}
