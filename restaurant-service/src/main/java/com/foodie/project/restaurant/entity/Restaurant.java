package com.foodie.project.restaurant.entity;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurant_Entity")
@Getter
@Setter
public class Restaurant {
    @Id
    private String id;
    private String name;
    private String address;
    private String phone;

    @ElementCollection
    private List<String> pictures = new ArrayList<>();
    private boolean open = false;
    private LocalTime openTime;
    private LocalTime closeTime;
}
