package com.foodie.project.restaurant.controller;

import com.foodie.project.restaurant.Response.ApiResponse;
import com.foodie.project.restaurant.dto.RestaurantDto;
import com.foodie.project.restaurant.service.RestaurantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/restaurant")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    // ✅ 1. CREATE RESTAURANT
    @PostMapping
    public ResponseEntity<RestaurantDto> addRestaurant(@RequestBody RestaurantDto restaurantDto) {
        RestaurantDto savedRestaurant = restaurantService.addRestaurant(restaurantDto);
        return new ResponseEntity<>(savedRestaurant, HttpStatus.CREATED);
    }

    // ✅ 2. GET ALL RESTAURANTS (PAGINATION)
    @GetMapping
    public ResponseEntity<Page<RestaurantDto>> getAllRestaurants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {

        Pageable pageable = sortDir.equalsIgnoreCase("asc")
                ? org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(sortBy).ascending())
                : org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(sortBy).descending());

        Page<RestaurantDto> restaurants = restaurantService.getAllRestaurant(pageable);
        return ResponseEntity.ok(restaurants);
    }

    // ✅ 3. GET RESTAURANT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> getRestaurantById(@PathVariable("id") String id) {
        RestaurantDto restaurant = restaurantService.getRestaurantById(id);
        System.out.println("retires ");
        return ResponseEntity.ok(restaurant);
    }

    // ✅ 4. UPDATE RESTAURANT
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDto> updateRestaurant(
            @RequestBody RestaurantDto restaurantDto,
            @PathVariable("id") String id) {

        RestaurantDto updatedRestaurant = restaurantService.updateRestaurant(restaurantDto, id);
        return ResponseEntity.ok(updatedRestaurant);
    }

}