package com.foodie.project.food.repo;

import com.foodie.project.food.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodItemRepo extends JpaRepository<FoodItem, String> {
}
