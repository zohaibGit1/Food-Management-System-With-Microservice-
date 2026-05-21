package com.foodie.project.food.service.external;
//This is class i have commented because i am using the web client for micorservices commmunication
//And the class which i have commented is the 2 ways of microservies communincation this is used in the industry
//package com.foodie.project.food.service.external;

import com.foodie.project.food.cons.AppConstant;
import com.foodie.project.food.dto.RestaurantDto;
import com.foodie.project.food.fallbackController.FallbackRestaurant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = AppConstant.RESTAURANT_URL  , fallback = FallbackRestaurant.class) // Annotates with the feign client
// url specifies the where the services of the restaurant services is running
public interface RestaurantFeignClient {

    // get the restaurant by id
    @GetMapping("/api/v1/restaurant/{id}")
    RestaurantDto getResById(@PathVariable ("id") String resId);

    // get all restaurant details
    @GetMapping("/api/v1/restaurant")
    List<RestaurantDto> getAll();

    // To add the restaurant
    @PostMapping("/api/v1/restaurant")
    RestaurantDto createRestaurant(@RequestBody RestaurantDto restaurantDto);

    // To delete the restaurant
    @DeleteMapping("/api/v1/restaurant/{id}")
    void deleteRestaurant(@PathVariable("id") String resId);

}
