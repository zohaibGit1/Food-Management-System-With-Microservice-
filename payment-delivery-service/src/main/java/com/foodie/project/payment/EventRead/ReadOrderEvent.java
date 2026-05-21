package com.foodie.project.payment.EventRead;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReadOrderEvent {

    private String orderId;
    private LocalDate orderPlacedDate;
    private BigDecimal orderAmount;
    private String orderStatus;
    private String paymentMethod;
    private String userId;
    private String restaurantId;
}
