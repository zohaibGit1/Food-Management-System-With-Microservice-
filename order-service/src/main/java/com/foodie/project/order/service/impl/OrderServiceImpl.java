package com.foodie.project.order.service.impl;

import com.foodie.project.order.dto.OrderEvent;
import com.foodie.project.order.entity.Order;
import com.foodie.project.order.repo.OrderRepo;
import com.foodie.project.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final ModelMapper modelMapper;
    private final StreamBridge streamBridge;

    @Override
    public OrderEvent createOrderEvent(OrderEvent orderEvent) {

        Order order = convertEventToEntity(orderEvent);

        order.setOrderId(UUID.randomUUID().toString());
        order.setOrderPlacedDate(LocalDate.now());
        order.setOrderStatus("PLACED");

        Order savedOrder = orderRepo.save(order);

        log.info("Order Id {}", savedOrder.getOrderId());
        log.info("Order Amount {}", savedOrder.getOrderAmount());
        log.info("Order Placed At {}", savedOrder.getOrderPlacedDate());

        OrderEvent orderEvent1 = new OrderEvent(
                savedOrder.getOrderId(),
                savedOrder.getOrderPlacedDate(),
                savedOrder.getOrderAmount(),
                savedOrder.getOrderStatus(),
                savedOrder.getPaymentMethod(),
                savedOrder.getUserId(),
                savedOrder.getRestaurantId()
        );

        Message<OrderEvent> message = MessageBuilder
                .withPayload(orderEvent1)
                .build();

        streamBridge.send("orderCreated-out-0", message);

        System.out.println("Event Published");
        return orderEvent1;
    }

    public OrderEvent convertEntityToEvent(Order order) {
        return modelMapper.map(order, OrderEvent.class);
    }

    public Order convertEventToEntity(OrderEvent orderEvent) {
        return modelMapper.map(orderEvent, Order.class);
    }

}
