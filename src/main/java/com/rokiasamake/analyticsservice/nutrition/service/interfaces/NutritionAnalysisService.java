package com.rokiasamake.analyticsservice.nutrition.service.interfaces;

import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;

import java.util.UUID;

public interface NutritionAnalysisService {

    NutritionAnalysisResponse analyzeNutrition(
            UUID memberId
    );

}