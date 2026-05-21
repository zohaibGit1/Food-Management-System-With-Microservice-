package com.foodie.project.food.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    /*
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }*/

    // This is the another method of using async coding.
//    @Bean
//    @LoadBalanced
//    public WebClient.Builder webClient() {
//        return WebClient.builder();
//    }

}
