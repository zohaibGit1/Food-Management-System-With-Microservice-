package com.foodie.project.food.controller;


import com.foodie.project.food.dto.FoodItemDto;
import com.foodie.project.food.service.FoodItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    // ✅ Create Food Item
    @PostMapping
    public ResponseEntity<FoodItemDto> createFoodItem(@RequestBody FoodItemDto foodItemDto) {
        FoodItemDto createdFoodItem = foodItemService.createFoodItem(foodItemDto);
        return new ResponseEntity<>(createdFoodItem, HttpStatus.CREATED);
    }

    // ✅ Get Food Item by ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodItemDto> getFoodItemById(@PathVariable("id") String id) {
        FoodItemDto foodItem = foodItemService.getFoodItemById(id);
        return ResponseEntity.ok(foodItem);
    }

    // ✅ Get All Food Items
    @GetMapping
    public ResponseEntity<List<FoodItemDto>> getAllFoodItems() {
        List<FoodItemDto> foodItems = foodItemService.getAllFoodItem();
        return ResponseEntity.ok(foodItems);
    }

//    Header Filter used configured for the food-service in the api gateway
    @GetMapping("/headers/{id}")
    public String getFood(
            @PathVariable String id,
            @RequestHeader("Authorization") String foodId
    ) {
        return "Food ID from Gateway: " + foodId;
    }
}
