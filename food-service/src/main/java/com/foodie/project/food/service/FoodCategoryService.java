package com.foodie.project.food.service;

import com.foodie.project.food.dto.FoodCategoryDtoWithFoodItem;

public interface FoodCategoryService {
    FoodCategoryDtoWithFoodItem getFoodCategoryById(String id);

    FoodCategoryDtoWithFoodItem createFoodCategory(FoodCategoryDtoWithFoodItem foodCategoryDto);

    void deleteFoodCategory(String id);


}
