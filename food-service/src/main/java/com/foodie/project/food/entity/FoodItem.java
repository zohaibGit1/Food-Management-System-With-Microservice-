package com.foodie.project.food.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.foodie.project.food.cons.FoodType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "food_item")
@Getter
@Setter
public class FoodItem {

    @Id
    private String id;
    private String title;

    private String description;

    private int quantity;

    private boolean outOfStock = true;

    @Enumerated(EnumType.STRING)
    private FoodType foodType = FoodType.VEG;

    @ManyToOne
    @JsonBackReference
    private FoodCategory category;

    // Store restaurant ID
    private String restaurantId;

}
