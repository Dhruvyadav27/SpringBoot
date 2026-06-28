package org.example;

import org.springframework.stereotype.Component;

@Component
public class a {
    private OrderService orderService;

    public a(OrderService orderService) {
        this.orderService = orderService;
    }
}
