package com.foodie.project.food.service;

import com.foodie.project.food.dto.FoodItemDto;

import java.util.List;

public interface FoodItemService {

    FoodItemDto createFoodItem(FoodItemDto foodItemDto);

    FoodItemDto getFoodItemById(String foodItemId);

    List<FoodItemDto> getAllFoodItem();

}
