package com.foodie.project.restaurant.service.impl;

import com.foodie.project.restaurant.dto.RestaurantDto;
import com.foodie.project.restaurant.entity.Restaurant;
import com.foodie.project.restaurant.repo.RestaurantRepo;
import com.foodie.project.restaurant.service.RestaurantService;
import com.foodie.project.restaurant.utils.Create;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final static Logger log = LoggerFactory.getLogger(RestaurantServiceImpl.class);

    private final RestaurantRepo restaurantRepo;
    private final ModelMapper modelMapper;

    public RestaurantServiceImpl(RestaurantRepo restaurantRepo, ModelMapper modelMapper) {
        this.restaurantRepo = restaurantRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public RestaurantDto addRestaurant(RestaurantDto restaurantDto) {
        // Dto -> Entity
        Restaurant res = modelMapper.map(restaurantDto, Restaurant.class);
        res.setId(Create.GenerateID());

        // Restaurant Save
        Restaurant savedRestaurant = restaurantRepo.save(res);
        log.info("Saved Restaurant {}", savedRestaurant);

        // Entity -> Dto
        return modelMapper.map(savedRestaurant, RestaurantDto.class);
    }

    @Override
    public Page<RestaurantDto> getAllRestaurant(Pageable pageable) {
        return restaurantRepo.findAll(pageable)
                .map(restaurant -> modelMapper.map(restaurant, RestaurantDto.class));
    }

    @Override
    public RestaurantDto getRestaurantById(String resId) {
        Restaurant restaurant = restaurantRepo.
                findById(resId).orElseThrow(() -> new RuntimeException("Restaurant With the ID Not Found"));
        log.info("Restaurant Details {}", restaurant);
        return modelMapper.map(restaurant, RestaurantDto.class);
    }

    @Override
    public RestaurantDto updateRestaurant(RestaurantDto dto, String resId) {

        // 1. Fetch existing restaurant
        Restaurant restaurant = restaurantRepo.findById(resId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + resId));

        // 2. Update fields (only if present)
        if (dto.getName() != null) {
            restaurant.setName(dto.getName());
        }
        if (dto.getAddress() != null) {
            restaurant.setAddress(dto.getAddress());
        }
        if (dto.getPhone() != null) {
            restaurant.setPhone(dto.getPhone());
        }
        if (dto.getPictures() != null && !dto.getPictures().isEmpty()) {
            restaurant.setPictures(dto.getPictures());
        }
        // boolean (always update)
        restaurant.setOpen(dto.isOpen());
        if (dto.getOpenTime() != null) {
            restaurant.setOpenTime(dto.getOpenTime());
        }
        if (dto.getCloseTime() != null) {
            restaurant.setCloseTime(dto.getCloseTime());
        }
        // 3. Save updated entity
        Restaurant updatedRestaurant = restaurantRepo.save(restaurant);
        // 4. Return DTO
        return modelMapper.map(updatedRestaurant, RestaurantDto.class);
    }
}