package com.foodie.project.food.repo;

import com.foodie.project.food.entity.FoodCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodCategoryRepo extends JpaRepository<FoodCategory, String> {
}
