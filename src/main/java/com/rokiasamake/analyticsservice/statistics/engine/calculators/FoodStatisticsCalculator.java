package com.rokiasamake.analyticsservice.statistics.engine.calculators;

import com.rokiasamake.analyticsservice.client.response.FoodJournalResponse;
import com.rokiasamake.analyticsservice.statistics.engine.result.FoodStatisticsResult;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class FoodStatisticsCalculator {

    public FoodStatisticsResult calculate(
            List<FoodJournalResponse> meals
    ) {

        if (meals == null || meals.isEmpty()) {

            return FoodStatisticsResult.builder()
                    .totalMeals(0)
                    .build();
        }

        Map<String, Long> map =
                meals.stream()
                        .collect(Collectors.groupingBy(
                                m -> m.mealType().name(),
                                Collectors.counting()));

        String dominant =
                map.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("UNKNOWN");

        return FoodStatisticsResult.builder()

                .dominantMealType(dominant)

                .breakfastCount(count(meals, "BREAKFAST"))

                .lunchCount(count(meals, "LUNCH"))

                .dinnerCount(count(meals, "DINNER"))

                .snackCount(count(meals, "SNACK"))

                .totalMeals(meals.size())

                .build();

    }

    private Integer count(
            List<FoodJournalResponse> meals,
            String meal
    ) {

        return (int) meals.stream()
                .filter(m ->
                        m.mealType().name().equals(meal))
                .count();

    }

}