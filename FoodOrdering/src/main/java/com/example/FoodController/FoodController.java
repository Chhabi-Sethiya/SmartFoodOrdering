package com.example.FoodController;

import com.example.FoodService.FoodRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@RestController
public class FoodController {

    @Autowired
    private FoodRecommendationService foodRecommendationService;

    @GetMapping("/food/default")
    public Map<String, Object> getDefaultFood() {
        return foodRecommendationService.getDefaultFood();
    }

    @GetMapping("/food/veg")
    public Map<String, Object> getVegFood() {
        return foodRecommendationService.getVegFood();
    }

    @GetMapping("/food/nonveg")
    public Map<String, Object> getNonVegFood() {
        return foodRecommendationService.getNonVegFood();
    }

    @GetMapping("/food/recommendation")
    public Map<String, Object> getRecommendation() {
        return foodRecommendationService.getRecommendation();
    }
}