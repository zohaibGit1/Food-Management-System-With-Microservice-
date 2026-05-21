package com.foodie.project.order.service;

import com.foodie.project.order.dto.OrderEvent;

public interface OrderService {
    OrderEvent createOrderEvent(OrderEvent orderEvent);
}
