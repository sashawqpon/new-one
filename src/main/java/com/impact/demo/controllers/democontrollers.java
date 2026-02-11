package com.impact.demo.controllers;
import com.impact.demo.services.hiservice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class democontrollers {
    private final hiservice hello_service = new hiservice();
    @GetMapping ("/")
    public String hi_say(){
        return hello_service.sayhi();
    }
}
