package org.example;

import org.springframework.stereotype.Component;

//@Component can't use here
public class User {
    private String name;
    private int  age;
    public User(String name, int age){
        this.name = name;
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void getName() {
        System.out.println(name);;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}
