package com.foodie.project.food.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException() {
        System.out.println("Resource Not Found...!!");;
    }
}
