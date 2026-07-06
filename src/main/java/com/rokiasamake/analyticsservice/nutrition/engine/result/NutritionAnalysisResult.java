package com.rokiasamake.analyticsservice.nutrition.engine.result;

import lombok.Builder;

import java.util.List;

@Builder
public record NutritionAnalysisResult(

        Integer nutritionScore,

        Double averageGlycemicIndex,

        List<String> recommendedFoods,

        List<String> foodsToLimit,

        List<String> foodsToAvoid,

        Integer fiberScore,

        Integer proteinScore,

        Integer antiInflammatoryScore

) {
}