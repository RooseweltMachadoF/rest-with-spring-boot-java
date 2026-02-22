package com.example.rest_with_spring_boot_java.controllers;

import com.example.rest_with_spring_boot_java.model.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private static final String template = "Hello, %s!";
    private final AtomicLong id = new AtomicLong();

    // http://localhost:8080/greeting?name=Leandro
    @RequestMapping("/greeting")
    public Greeting greeting(@RequestParam(value = "name" , defaultValue = "World") String name){
        return new Greeting(id.incrementAndGet() , String.format(template, name));
    }
}
