package com.rokiasamake.analyticsservice.nutrition.service.impl;

import com.rokiasamake.analyticsservice.model.TrackingAnalyticsData;
import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;
import com.rokiasamake.analyticsservice.nutrition.engine.NutritionEngine;
import com.rokiasamake.analyticsservice.nutrition.engine.result.NutritionAnalysisResult;
import com.rokiasamake.analyticsservice.nutrition.mapper.NutritionAnalysisMapper;
import com.rokiasamake.analyticsservice.nutrition.service.interfaces.NutritionAnalysisService;
import com.rokiasamake.analyticsservice.tracking.service.interfaces.TrackingDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NutritionAnalysisServiceImpl
        implements NutritionAnalysisService {

    private final TrackingDataService trackingDataService;
    private final NutritionEngine nutritionEngine;
    private final NutritionAnalysisMapper mapper;

    @Override
    public NutritionAnalysisResponse analyzeNutrition(
            UUID memberId) {

        TrackingAnalyticsData tracking =
                trackingDataService.getTrackingData(memberId);

        NutritionAnalysisResult result =
                nutritionEngine.analyze(
                        tracking.foods()
                );

        return mapper.toResponse(result);

    }

}