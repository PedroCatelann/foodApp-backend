package com.foodapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FoodAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(FoodAppApplication.class, args);
    }
}
