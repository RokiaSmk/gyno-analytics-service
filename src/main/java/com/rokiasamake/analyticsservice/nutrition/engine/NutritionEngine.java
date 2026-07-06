package com.rokiasamake.analyticsservice.nutrition.engine;

import com.rokiasamake.analyticsservice.client.response.FoodJournalResponse;
import com.rokiasamake.analyticsservice.nutrition.engine.calculators.FoodRecommendationCalculator;
import com.rokiasamake.analyticsservice.nutrition.engine.calculators.GlycemicIndexCalculator;
import com.rokiasamake.analyticsservice.nutrition.engine.calculators.NutrientCalculator;
import com.rokiasamake.analyticsservice.nutrition.engine.calculators.NutritionScoreCalculator;
import com.rokiasamake.analyticsservice.nutrition.engine.result.NutritionAnalysisResult;
import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.repository.FoodKnowledgeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class NutritionEngine {

    private final FoodKnowledgeRepository repository;

    private final NutritionScoreCalculator nutritionScoreCalculator;
    private final GlycemicIndexCalculator glycemicIndexCalculator;
    private final NutrientCalculator nutrientCalculator;
    private final FoodRecommendationCalculator recommendationCalculator;

    public NutritionAnalysisResult analyze(
            List<FoodJournalResponse> meals
    ) {

        Set<UUID> ids = meals.stream()
                .flatMap(meal -> meal.foodIds().stream())
                .collect(Collectors.toSet());

        List<FoodKnowledge> foods = repository.findAllById(ids);

        return NutritionAnalysisResult.builder()

                .nutritionScore(
                        nutritionScoreCalculator.calculate(foods)
                )

                .averageGlycemicIndex(
                        glycemicIndexCalculator.calculate(foods)
                )

                .recommendedFoods(
                        recommendationCalculator.recommendedFoods(foods)
                )

                .foodsToLimit(
                        recommendationCalculator.foodsToLimit(foods)
                )

                .foodsToAvoid(
                        recommendationCalculator.foodsToAvoid(foods)
                )

                .fiberScore(
                        nutrientCalculator.calculateFiberScore(foods)
                )

                .proteinScore(
                        nutrientCalculator.calculateProteinScore(foods)
                )

                .antiInflammatoryScore(
                        nutrientCalculator.calculateAntiInflammatoryScore(foods)
                )

                .build();

    }

}