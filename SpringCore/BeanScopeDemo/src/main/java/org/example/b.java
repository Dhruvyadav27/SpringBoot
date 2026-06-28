package org.example;

import org.springframework.stereotype.Component;

@Component

public class b {
    private OrderService orderService;

    public b(OrderService orderService) {
        this.orderService = orderService;
    }
}
