package com.foodie.project.food.dto;

import com.foodie.project.food.cons.FoodType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FoodItemDto {

    private String id;
    private String title;
    private String description;
    private int quantity;
    private boolean outOfStock = true;
    private FoodType foodType;
    private String categoryId;
    private FoodCategoryDto foodCategory;
    private String restaurantId;
    private RestaurantDto restaurant;

}
