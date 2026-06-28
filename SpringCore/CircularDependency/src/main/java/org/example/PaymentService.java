package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentService {
    @Autowired
    OrderService order;

//    public PaymentService(OrderService order) {
//        this.order = order;
//    }

public void pay(){
    System.out.println("payment done!");

    order.getOrderDetails();
}
}
