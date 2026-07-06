package com.rokiasamake.analyticsservice.nutrition.service.interfaces;

import com.rokiasamake.analyticsservice.nutrition.dto.response.FoodKnowledgeResponse;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;

import java.util.List;

public interface FoodKnowledgeService {

    FoodKnowledgeResponse getFood(
            String foodName
    );

    List<FoodKnowledgeResponse> getAllFoods();

    List<FoodKnowledgeResponse> searchFoods(
            String keyword
    );

    List<FoodKnowledgeResponse> getFoodsByCategory(
            FoodCategory category
    );

    List<FoodKnowledgeResponse> getFoodsByRecommendation(
            RecommendationLevel recommendationLevel
    );

}