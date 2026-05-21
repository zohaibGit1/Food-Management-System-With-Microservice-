package com.foodie.project.restaurant.utils;

import java.util.UUID;

public class Create {

    public static String GenerateID() {
        return UUID.randomUUID().toString();
    }
}
