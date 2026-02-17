package com.example.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IngredientExtractor {

    public static List<String> extract(Map<String, Object> meal) {
        List<String> ingredients = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            String key = "strIngredient" + i;
            Object value = meal.get(key);

            if (value != null) {
                String ingredient = value.toString().trim();
                if (!ingredient.isEmpty()) {
                    ingredients.add(ingredient);
                }
            }
        }
        return ingredients;
    }
}
