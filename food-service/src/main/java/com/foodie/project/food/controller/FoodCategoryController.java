package com.foodie.project.food.controller;

import com.foodie.project.food.dto.FoodCategoryDtoWithFoodItem;
import com.foodie.project.food.service.FoodCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/food-categories")
public class FoodCategoryController {

    private final FoodCategoryService foodCategoryService;

    public FoodCategoryController(FoodCategoryService foodCategoryService) {
        this.foodCategoryService = foodCategoryService;
    }

    // ✅ Create Category
    @PostMapping
    public ResponseEntity<FoodCategoryDtoWithFoodItem> createFoodCategory(
            @RequestBody FoodCategoryDtoWithFoodItem foodCategoryDto) {

        FoodCategoryDtoWithFoodItem createdCategory =
                foodCategoryService.createFoodCategory(foodCategoryDto);

        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    // ✅ Get Category by ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodCategoryDtoWithFoodItem> getFoodCategoryById(
            @PathVariable String id) {

        FoodCategoryDtoWithFoodItem category =
                foodCategoryService.getFoodCategoryById(id);

        return ResponseEntity.ok(category);
    }

    // ✅ Delete Category
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFoodCategory(@PathVariable String id) {

        foodCategoryService.deleteFoodCategory(id);

        return ResponseEntity.ok("Food Category deleted successfully");
    }
}
