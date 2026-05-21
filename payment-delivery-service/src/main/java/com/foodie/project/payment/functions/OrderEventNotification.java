package com.foodie.project.payment.functions;

import com.foodie.project.payment.EventRead.ReadOrderEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class OrderEventNotification {

    @Bean
    public Consumer<ReadOrderEvent> paymentEvent() {
        return readOrderEvent -> {
            System.out.println("Order Event Received");
            System.out.println("Delivery Process Started");
            System.out.println("Order ID" + readOrderEvent.getOrderId());
            System.out.println("Order Amount" + readOrderEvent.getOrderAmount());
            System.out.println("____fine____");
        };
    }

}
