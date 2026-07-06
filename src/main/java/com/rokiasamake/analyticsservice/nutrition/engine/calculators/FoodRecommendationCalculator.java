package com.rokiasamake.analyticsservice.nutrition.engine.calculators;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FoodRecommendationCalculator {

    public List<String> recommendedFoods(List<FoodKnowledge> foods) {

        return foods.stream()

                .filter(food ->
                        food.getRecommendationLevel() == RecommendationLevel.RECOMMENDED)

                .map(FoodKnowledge::getFoodName)

                .distinct()

                .toList();

    }

    public List<String> foodsToLimit(List<FoodKnowledge> foods) {

        return foods.stream()

                .filter(food ->
                        food.getRecommendationLevel() == RecommendationLevel.LIMIT)

                .map(FoodKnowledge::getFoodName)

                .distinct()

                .toList();

    }

    public List<String> foodsToAvoid(List<FoodKnowledge> foods) {

        return foods.stream()

                .filter(food ->
                        food.getRecommendationLevel() == RecommendationLevel.AVOID)

                .map(FoodKnowledge::getFoodName)

                .distinct()

                .toList();

    }

}