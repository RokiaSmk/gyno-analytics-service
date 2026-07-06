package com.rokiasamake.analyticsservice.nutrition.dto.request;

import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodOrigin;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateFoodKnowledgeRequest(

        @NotBlank
        String foodName,

        @NotNull
        FoodCategory category,

        Integer glycemicIndex,

        @NotNull
        Boolean richInFiber,

        @NotNull
        Boolean richInProtein,

        @NotNull
        Boolean antiInflammatory,

        @NotNull
        Boolean recommendedForPcos,

        @NotNull
        Boolean recommendedForEndometriosis,

        @NotNull
        RecommendationLevel recommendationLevel,

        String description,

        String recommendation,

        List<String> alternatives,

        @NotNull
        FoodOrigin origin

) {
}