package com.example.service;

import com.example.model.MealResponse;
import com.example.model.MealResult;
import com.example.util.IngredientExtractor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class MealService {

    private static final String API_URL =
            "https://www.themealdb.com/api/json/v1/1/search.php?s=";

    public MealResult findMealWithLeastIngredients() {
        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper mapper = new ObjectMapper();

        MealResponse response =
                restTemplate.getForObject(API_URL, MealResponse.class);

        if (response == null || response.getMeals() == null) {
            throw new RuntimeException("No meals returned from API");
        }

        int minCount = Integer.MAX_VALUE;
        Map<String, List<String>> mealMap = new HashMap<>();

        for (Map<String, Object> meal : response.getMeals()) {
            List<String> ingredients = IngredientExtractor.extract(meal);
            int count = ingredients.size();

            if (count < minCount) {
                minCount = count;
                mealMap.clear();
                mealMap.put((String) meal.get("strMeal"), ingredients);
            } else if (count == minCount) {
                mealMap.put((String) meal.get("strMeal"), ingredients);
            }
        }

        return new MealResult(minCount, mealMap);
    }
}
