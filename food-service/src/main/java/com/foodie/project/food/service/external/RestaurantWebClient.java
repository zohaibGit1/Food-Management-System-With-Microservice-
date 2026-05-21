//package com.foodie.project.food.service.external;
//
//import com.foodie.project.food.cons.AppConstant;
//import com.foodie.project.food.dto.RestaurantDto;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.List;
//
//@Service
//public class RestaurantWebClient {
//
//    @Autowired
//    private WebClient.Builder webClientBuilder;;
//
//    public RestaurantDto getById(String resId) {
//        RestaurantDto restaurantDto = webClientBuilder.baseUrl(AppConstant.RESTAURANT_URL).build()
//                .get()
//                .uri("/api/v1/restaurant/{id}", resId)
//                .retrieve()
//                .bodyToMono(RestaurantDto.class) // body to mono mean we are getting one object of restaurant here
//                .block(); // block means we are using the blocking here means ssynchronous
//        return restaurantDto;
//    }
//
//    // get all restauranta
//    public List<RestaurantDto> getAll() {
//        List<RestaurantDto> restaurantDto = webClientBuilder.baseUrl(AppConstant.RESTAURANT_URL).build()
//                .get()
//                .uri("/api/v1/restaurant")
//                .retrieve()
//                .bodyToFlux(RestaurantDto.class) // body to flux mean we are getting all object of restaurant here
//                .collectList()
//                .block();// block means we are using the blocking here means ssynchronous
//        return restaurantDto;
//    }
//
//    // for post we can use
//    public RestaurantDto createRes(RestaurantDto newRestaurant) {
//        return webClientBuilder.baseUrl(AppConstant.RESTAURANT_URL).build() // It will return the restaurant dto
//                .post()
//                .uri("/api/v1/restaurant")
//                .bodyValue(newRestaurant) // new object creation
//                .retrieve()
//                .bodyToMono(RestaurantDto.class)
//                .block();
//    }
//
//}
