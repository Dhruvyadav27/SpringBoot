package org.example;

import org.example.Payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    //field dependency injection

//    @Autowired
   private PaymentService payment;

   //setter dipendency injection
//    @Autowired
//    public void setPayment(PaymentService payment) {
//        this.payment = payment;
//    }

   @Autowired
   public OrderService(PaymentService payment){ //constructor dipendency injection
       this.payment =payment;
   }
    //private PaymentService service;
//    public OrderService(PaymentService service){
//        this.service = service;
//    }

    public void placeOrder(){

        payment.pay();
        System.out.println("order placed");
    }
}
