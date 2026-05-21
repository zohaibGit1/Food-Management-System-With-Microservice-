package com.foodie.project.food.fallbackController;

import com.foodie.project.food.dto.RestaurantDto;
import com.foodie.project.food.service.external.RestaurantFeignClient;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FallbackRestaurant implements RestaurantFeignClient {

    @Override
    public RestaurantDto getResById(String resId) {
        System.out.println("Restaurant Service is  down..!!");
        return null;
    }

    @Override
    public List<RestaurantDto> getAll() {
        return List.of();
    }

    @Override
    public RestaurantDto createRestaurant(RestaurantDto restaurantDto) {
        return null;
    }

    @Override
    public void deleteRestaurant(String resId) {

    }
}
