package com.rokiasamake.analyticsservice.nutrition.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record NutritionAnalysisResponse(

        Double nutritionScore,

        Double averageGlycemicIndex,

        Double fiberScore,

        Double proteinScore,

        Double antiInflammatoryScore,

        List<String> recommendedFoods,

        List<String> foodsToLimit,

        List<String> foodsToAvoid

) {
}