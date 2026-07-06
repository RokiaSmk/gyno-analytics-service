package com.rokiasamake.analyticsservice.nutrition.dto.response;

import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodOrigin;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record FoodKnowledgeResponse(

        UUID id,

        String foodName,

        FoodCategory category,

        Integer glycemicIndex,

        Boolean richInFiber,

        Boolean richInProtein,

        Boolean antiInflammatory,

        Boolean recommendedForPcos,

        Boolean recommendedForEndometriosis,

        RecommendationLevel recommendationLevel,

        String description,

        String recommendation,

        List<String> alternatives,

        FoodOrigin origin,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}