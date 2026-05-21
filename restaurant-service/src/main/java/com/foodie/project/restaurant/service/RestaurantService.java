package com.foodie.project.restaurant.service;

import com.foodie.project.restaurant.dto.RestaurantDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RestaurantService {

    RestaurantDto addRestaurant(RestaurantDto restaurantDto);

    Page<RestaurantDto> getAllRestaurant(Pageable pageable);

    RestaurantDto getRestaurantById(String resId);

    RestaurantDto updateRestaurant(RestaurantDto restaurantDto, String resId);
}
