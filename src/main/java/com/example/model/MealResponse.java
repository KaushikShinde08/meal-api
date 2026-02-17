package com.example.model;

import java.util.List;
import java.util.Map;

public class MealResponse {

    private List<Map<String, Object>> meals;

    public List<Map<String, Object>> getMeals() {
        return meals;
    }

    public void setMeals(List<Map<String, Object>> meals) {
        this.meals = meals;
    }
}
