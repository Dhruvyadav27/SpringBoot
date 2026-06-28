package com.project1.project1;
//import org.springframework.stereotype.Component;
import com.project1.project1.Dog;
import org.springframework.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
public class Car {
    @Autowired
    private Dog dog;
    @GetMapping("/ok")
    public String ok(){
        return dog.fun();
    }
}
