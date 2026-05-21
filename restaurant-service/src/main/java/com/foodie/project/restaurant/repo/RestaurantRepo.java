package com.foodie.project.restaurant.repo;

import com.foodie.project.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepo extends JpaRepository<Restaurant,String> {


}
