package com.foodie.project.food.service.impl;

import com.foodie.project.food.dto.FoodItemDto;
import com.foodie.project.food.dto.RestaurantDto;
import com.foodie.project.food.entity.FoodCategory;
import com.foodie.project.food.entity.FoodItem;
import com.foodie.project.food.exception.ResourceNotFoundException;
import com.foodie.project.food.repo.FoodCategoryRepo;
import com.foodie.project.food.repo.FoodItemRepo;
import com.foodie.project.food.service.FoodItemService;
import com.foodie.project.food.service.external.RestaurantFeignClient;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FoodItemImpl implements FoodItemService {

    private final FoodItemRepo foodItemRepo;
    private final ModelMapper modelMapper;
    private final FoodCategoryRepo foodCategoryRepo;
    private final RestaurantFeignClient restaurantFeignClient;

    public FoodItemImpl(FoodItemRepo foodItemRepo, ModelMapper modelMapper, FoodCategoryRepo foodCategoryRepo, RestaurantFeignClient restaurantFeignClient) {
        this.foodItemRepo = foodItemRepo;
        this.modelMapper = modelMapper;
        this.foodCategoryRepo = foodCategoryRepo;
        this.restaurantFeignClient = restaurantFeignClient;
    }

    //    private final RestaurantWebClient restaurantWebClient;
//    private final WebClient webClient;

//    public FoodItemImpl(FoodItemRepo foodItemRepo, ModelMapper modelMapper, FoodCategoryRepo foodCategoryRepo, RestaurantWebClient restaurantWebClient) {
//        this.foodItemRepo = foodItemRepo;
//        this.modelMapper = modelMapper;
//        this.foodCategoryRepo = foodCategoryRepo;
//        this.restaurantWebClient = restaurantWebClient;
//    }

    //    private final RestTemplate restTemplate; // Since we are using the feign client we will comment it out
//    private final RestaurantClient restaurantClient;
//    public FoodItemImpl(FoodItemRepo foodItemRepo, ModelMapper modelMapper, FoodCategoryRepo foodCategoryRepo, RestTemplate restTemplate) {
//        this.foodItemRepo = foodItemRepo;
//        this.modelMapper = modelMapper;
//        this.foodCategoryRepo = foodCategoryRepo;
//        this.restTemplate = restTemplate;
//    }
//    public FoodItemImpl(FoodItemRepo foodItemRepo, ModelMapper modelMapper, FoodCategoryRepo foodCategoryRepo, RestaurantClient restaurantClient) {
//        this.foodItemRepo = foodItemRepo;
//        this.modelMapper = modelMapper;
//        this.foodCategoryRepo = foodCategoryRepo;
//        this.restaurantClient = restaurantClient;
//    }

    @Override
    public FoodItemDto createFoodItem(FoodItemDto foodItemDto) {
        // Dto to entity
        FoodItem foodItem = convertDtoToEntity(foodItemDto);
        // Fetch a to save the food item in the specific category
        FoodCategory category = foodCategoryRepo.findById(foodItemDto.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        // set category
        foodItem.setCategory(category);
        foodItem.setId(UUID.randomUUID().toString());
        // Save to db
        FoodItem savedFoodItem = foodItemRepo.save(foodItem);
        return convertEntityToDto(savedFoodItem);
    }

    /*@Override
    Rest template method for consuming the api
    public FoodItemDto getFoodItemById(String foodItemId) {
        FoodItem foodItem = foodItemRepo.findById(foodItemId).
                orElseThrow(() -> new ResourceNotFoundException("Food Item with the id not found"));
        String url = "http://localhost:8080/api/v1/restaurant/" + foodItem.getRestaurantId();
        RestaurantDto restaurantDto = restTemplate.getForObject(url, RestaurantDto.class);*/
    /*@Override
    Feign Client method to consume api
    public FoodItemDto getFoodItemById(String foodItemId) {

        FoodItem foodItem = foodItemRepo.findById(foodItemId).
                orElseThrow(() -> new ResourceNotFoundException("Food Item with the id not found"));

        // calling the restaurant client to get restaurant by id
        RestaurantDto restaurantDto = restaurantClient.getResById(foodItem.getRestaurantId());*/

    // Last and the 3rd way of communicating the microservices.
    @Override
    public FoodItemDto getFoodItemById(String foodItemId) {

        FoodItem foodItem = foodItemRepo.findById(foodItemId).
                orElseThrow(() -> new ResourceNotFoundException("Food Item with the id not found"));

        RestaurantDto restaurantDto = restaurantFeignClient.getResById(foodItem.getRestaurantId());
//      RestaurantDto restaurantDto = restaurantWebClient.getById(foodItem.getRestaurantId());
        FoodItemDto foodItemDto = convertEntityToDto(foodItem);
        foodItemDto.setRestaurant(restaurantDto);
        return foodItemDto;
    }

    @Override
    public List<FoodItemDto> getAllFoodItem() {
        return foodItemRepo.findAll().stream()
                .map(this::convertEntityToDto)
                .toList();
    }

    // Create the restaurant
    public FoodItem convertDtoToEntity(FoodItemDto foodItemDto) {

        FoodItem foodItem = new FoodItem();

        foodItem.setTitle(foodItemDto.getTitle());
        foodItem.setDescription(foodItemDto.getDescription());
        foodItem.setQuantity(foodItemDto.getQuantity());
        foodItem.setOutOfStock(foodItemDto.isOutOfStock());
        foodItem.setFoodType(foodItemDto.getFoodType());

        // Manual mapping
        foodItem.setRestaurantId(foodItemDto.getRestaurantId());

        return foodItem;
    }


    public FoodItemDto convertEntityToDto(FoodItem foodItem) {
        return modelMapper.map(foodItem, FoodItemDto.class);
    }
}
