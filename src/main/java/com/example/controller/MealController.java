package com.example.controller;

import com.example.model.MealResult;
import com.example.service.MealService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @GetMapping("/meals/least-ingredients")
    public MealResult getMealWithLeastIngredients() {
        return mealService.findMealWithLeastIngredients();
    }
}
