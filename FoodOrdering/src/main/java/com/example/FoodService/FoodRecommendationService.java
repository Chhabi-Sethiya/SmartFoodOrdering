package com.example.FoodService;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;

import java.util.Map;

@Component
public class FoodRecommendationService {

    @Autowired
    private FoodService defaultFoodService;

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService vegFoodService;

    @Autowired
    @Lazy
    @Qualifier("nonVegFoodService")
    private FoodService nonVegFoodService;

    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    public Map<String, Object> getRecommendation() {
        return vegFoodService.getFoodDetails();
    }
}