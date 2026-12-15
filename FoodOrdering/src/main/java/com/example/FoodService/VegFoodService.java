package com.example.FoodService;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import java.util.Map;
import java.util.LinkedHashMap;

@Component
@Primary
public class VegFoodService implements FoodService {

    @Override
    public Map<String, Object> getFoodDetails() {

        Map<String, Object> food = new LinkedHashMap<>();

        food.put("foodType", "Vegetarian");
        food.put("foodName", "Paneer Butter Masala");
        food.put("price", 220);
        food.put("availability", "Available");

        return food;
    }
}
