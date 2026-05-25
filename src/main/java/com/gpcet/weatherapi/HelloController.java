package com.gpcet.weatherapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot";
    }
    @GetMapping("/")
    public String home() {
        return "Please enter city name using /weather/cityname";
    }
}