package com.foodie.project.food.service.impl;

import com.foodie.project.food.dto.FoodCategoryDtoWithFoodItem;
import com.foodie.project.food.entity.FoodCategory;
import com.foodie.project.food.exception.ResourceNotFoundException;
import com.foodie.project.food.repo.FoodCategoryRepo;
import com.foodie.project.food.service.FoodCategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FoodCategoryImpl implements FoodCategoryService {

    private final FoodCategoryRepo foodCategoryRepo;
    private final ModelMapper modelMapper;

    public FoodCategoryImpl(FoodCategoryRepo foodCategoryRepo, ModelMapper modelMapper) {
        this.foodCategoryRepo = foodCategoryRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public FoodCategoryDtoWithFoodItem getFoodCategoryById(String id) {
        FoodCategory foodCategory = foodCategoryRepo.findById(id).orElseThrow
                (() -> new ResourceNotFoundException("Food Category with the Id not Found"));
        return convertEntityToDto(foodCategory);
    }

    @Override
    public FoodCategoryDtoWithFoodItem createFoodCategory(FoodCategoryDtoWithFoodItem foodCategoryDto) {
        // Db to entity
        FoodCategory foodCategory = convertDtoToEntity(foodCategoryDto);
        foodCategory.setId(UUID.randomUUID().toString());
        // Saved entity
        FoodCategory savedFoodCategory = foodCategoryRepo.save(foodCategory);
        return convertEntityToDto(savedFoodCategory);
    }

    @Override
    public void deleteFoodCategory(String id) {
        foodCategoryRepo.deleteById(id);
    }

    public FoodCategory convertDtoToEntity(FoodCategoryDtoWithFoodItem foodCategoryDto) {
        return modelMapper.map(foodCategoryDto, FoodCategory.class);
    }

    public FoodCategoryDtoWithFoodItem convertEntityToDto(FoodCategory foodCategory) {
        return modelMapper.map(foodCategory, FoodCategoryDtoWithFoodItem.class);
    }
}
