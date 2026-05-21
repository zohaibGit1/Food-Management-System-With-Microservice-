package com.foodie.project.food.Request_Response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@Builder
public class Error_Response {

    private String message;
    private HttpStatus httpStatus;
}
