package org.example;

import org.springframework.stereotype.Component;

@Component
public class OrderService {

    //private PaymentService service;
//    public OrderService(PaymentService service){
//        this.service = service;
//    }

    public void placeOrder(){

        //service.payment();
        System.out.println("order placed");
    }
}
