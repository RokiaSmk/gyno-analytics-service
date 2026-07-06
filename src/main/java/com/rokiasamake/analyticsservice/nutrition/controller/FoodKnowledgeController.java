package com.rokiasamake.analyticsservice.nutrition.controller;

import com.rokiasamake.analyticsservice.nutrition.dto.response.FoodKnowledgeResponse;
import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import com.rokiasamake.analyticsservice.nutrition.service.interfaces.FoodKnowledgeService;
import com.rokiasamake.analyticsservice.nutrition.service.interfaces.NutritionAnalysisService;
import com.rokiasamake.analyticsservice.prediction.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(
        name = "🥗 Nutrition",
        description = "Base de connaissances nutritionnelles pour le SOPK, l'endométriose et la santé gynécologique."
)
@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/analytics/nutrition")
public class FoodKnowledgeController {

    private final FoodKnowledgeService service;
    private final NutritionAnalysisService nutritionAnalysisService;

    @GetMapping
    public ApiResponse<List<FoodKnowledgeResponse>> getAllFoods() {

        return ApiResponse.success(
                "Aliments récupérés avec succès.",
                service.getAllFoods()
        );

    }

    @GetMapping("/{foodName}")
    public ApiResponse<FoodKnowledgeResponse> getFood(
            @PathVariable String foodName) {

        return ApiResponse.success(
                "Aliment récupéré avec succès.",
                service.getFood(foodName)
        );

    }

    @GetMapping("/search")
    public ApiResponse<List<FoodKnowledgeResponse>> searchFoods(
            @RequestParam String keyword) {

        return ApiResponse.success(
                "Résultats de recherche.",
                service.searchFoods(keyword)
        );

    }

    @GetMapping("/category/{category}")
    public ApiResponse<List<FoodKnowledgeResponse>> getByCategory(
            @PathVariable FoodCategory category) {

        return ApiResponse.success(
                "Aliments récupérés avec succès.",
                service.getFoodsByCategory(category)
        );

    }

    @GetMapping("/recommendation/{level}")
    public ApiResponse<List<FoodKnowledgeResponse>> getByRecommendation(
            @PathVariable RecommendationLevel level) {

        return ApiResponse.success(
                "Aliments récupérés avec succès.",
                service.getFoodsByRecommendation(level)
        );

    }
    @GetMapping("/analyze")
    public ApiResponse<NutritionAnalysisResponse> analyzeNutrition(
            @RequestHeader("X-Member-Id") UUID memberId) {

        return ApiResponse.success(
                "Analyse nutritionnelle générée avec succès.",
                nutritionAnalysisService.analyzeNutrition(memberId)
        );

    }

}