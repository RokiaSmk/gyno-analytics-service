package com.rokiasamake.analyticsservice.healthInsight.service.impl;

import com.rokiasamake.analyticsservice.healthInsight.dto.response.HealthInsightResponse;
import com.rokiasamake.analyticsservice.healthInsight.engine.HealthInsightEngine;
import com.rokiasamake.analyticsservice.healthInsight.engine.result.HealthInsightResult;
import com.rokiasamake.analyticsservice.healthInsight.entity.HealthInsight;
import com.rokiasamake.analyticsservice.healthInsight.exception.HealthInsightNotFoundException;
import com.rokiasamake.analyticsservice.healthInsight.mapper.HealthInsightMapper;
import com.rokiasamake.analyticsservice.healthInsight.repository.HealthInsightRepository;
import com.rokiasamake.analyticsservice.healthInsight.service.interfaces.HealthInsightService;
import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;
import com.rokiasamake.analyticsservice.nutrition.service.interfaces.NutritionAnalysisService;
import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;
import com.rokiasamake.analyticsservice.prediction.service.interfaces.PredictionService;
import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;
import com.rokiasamake.analyticsservice.statistics.service.interfaces.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HealthInsightServiceImpl
        implements HealthInsightService {

    private final HealthInsightRepository repository;

    private final HealthInsightMapper mapper;

    private final HealthInsightEngine engine;

    private final PredictionService predictionService;

    private final StatisticsService statisticsService;

    private final NutritionAnalysisService nutritionAnalysisService;

    @Override
    public HealthInsightResponse generateHealthInsight(
            UUID memberId) {

        PredictionResponse prediction =
                predictionService.getLatestPrediction(memberId);

        StatisticsResponse statistics =
                statisticsService.getLatestStatistics(memberId);

        NutritionAnalysisResponse nutrition =
                nutritionAnalysisService.analyzeNutrition(memberId);

        HealthInsightResult result =
                engine.generate(
                        prediction,
                        statistics,
                        nutrition
                );

        HealthInsight insight =
                repository.findByMemberId(memberId)
                        .orElseGet(HealthInsight::new);

        insight.setMemberId(memberId);

        insight.setGlobalHealthScore(
                result.globalHealthScore());

        insight.setRiskLevel(
                result.riskLevel());

        insight.setCycleInsight(
                result.cycleInsight());

        insight.setSymptomInsight(
                result.symptomInsight());

        insight.setNutritionInsight(
                result.nutritionInsight());

        insight.setEmotionInsight(
                result.emotionInsight());

        insight.setGeneralRecommendation(
                result.generalRecommendation());

        HealthInsight saved =
                repository.save(insight);

        return mapper.toResponse(saved);

    }

    @Override
    public HealthInsightResponse getLatestHealthInsight(
            UUID memberId) {

        HealthInsight insight =
                repository.findByMemberId(memberId)
                        .orElseThrow(() ->
                                new HealthInsightNotFoundException(
                                        "Aucun insight disponible."
                                ));

        return mapper.toResponse(insight);

    }

}