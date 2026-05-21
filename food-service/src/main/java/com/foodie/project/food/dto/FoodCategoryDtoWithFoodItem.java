package com.foodie.project.food.dto;

import com.foodie.project.food.entity.FoodItem;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class FoodCategoryDtoWithFoodItem {
    private String id;
    private String name;
    private String description;
    private List<FoodItem> foodItems = new ArrayList<>();
}
