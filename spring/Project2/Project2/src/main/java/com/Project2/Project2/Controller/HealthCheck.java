package com.Project2.Project2.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HealthCheck {
    @GetMapping("/health-check")
    // public String getMethodName(@RequestParam String param) {
    //     return new String();
    // }
    
    public String healthCheck(){
         return "ok";
    }
}
