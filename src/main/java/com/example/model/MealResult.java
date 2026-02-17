package com.example.model;

import java.util.List;
import java.util.Map;

public class MealResult {

    private int ingredientCount;
    private Map<String, List<String>> meals;

    public MealResult(int ingredientCount, Map<String, List<String>> meals) {
        this.ingredientCount = ingredientCount;
        this.meals = meals;
    }

    public int getIngredientCount() {
        return ingredientCount;
    }

    public Map<String, List<String>> getMeals() {
        return meals;
    }
}
