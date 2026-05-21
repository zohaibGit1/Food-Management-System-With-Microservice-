package com.foodie.project.restaurant.Response;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {
    private LocalDateTime localDateTime;
    private HttpStatus httpStatus;
    private T data;
    private String message;
}
