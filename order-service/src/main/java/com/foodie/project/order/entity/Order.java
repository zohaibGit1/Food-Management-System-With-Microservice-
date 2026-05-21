package com.foodie.project.order.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "order_table")
@Data
public class Order {

    @Id
    private String orderId;
    private LocalDate orderPlacedDate;
    private BigDecimal orderAmount;
    private String orderStatus;
    private String paymentMethod;
    private String userId;
    private String restaurantId;

    public Order() {
    }

    public Order(String orderId, LocalDate orderPlacedDate, BigDecimal orderAmount,
                 String orderStatus, String paymentMethod, String userId, String restaurantId) {
        this.orderId = orderId;
        this.orderPlacedDate = orderPlacedDate;
        this.orderAmount = orderAmount;
        this.orderStatus = orderStatus;
        this.paymentMethod = paymentMethod;
        this.userId = userId;
        this.restaurantId = restaurantId;
    }
}
