package com.foodie.project.order.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {

    private String orderId;
    private LocalDate orderPlacedDate;
    private BigDecimal orderAmount;
    private String orderStatus;
    private String paymentMethod;
    private String userId;
    private String restaurantId;
}