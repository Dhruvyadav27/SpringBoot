package org.example;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService implements InitializingBean {

    Map<Integer, String> map;

    public CartService(){
        map = new HashMap<>();
        System.out.println("Cart Service constructor Called");
    }
//    public CartService() {
//        //map = new HashMap<>();
//        System.out.println("Cart Service Called");
//
//    }


    @Override
    public void afterPropertiesSet() throws Exception {
        map.put(1, "Dhruv");
        map.put(2, "dhruv");
    }
    public void addToCart(){
        System.out.println("addToCart");
    }

    public String getValue(int id){
        return map.get(id);
    }
}
