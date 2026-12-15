package com.example.FoodService;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;

import java.util.Map;
import java.util.LinkedHashMap;


    @Component
    @Lazy
    public class NonVegFoodService implements FoodService {

        public NonVegFoodService() {
            System.out.println("NonVegFoodService bean initialized");
        }

        @Override
        public Map<String, Object> getFoodDetails() {

            Map<String, Object> food = new LinkedHashMap<>();

            food.put("foodType", "Non-Vegetarian");
            food.put("foodName", "Butter Chicken");
            food.put("price", 280);
            food.put("availability", "Available");

            return food;
        }
    }
