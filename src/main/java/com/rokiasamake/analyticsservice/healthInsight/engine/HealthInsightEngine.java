package com.rokiasamake.analyticsservice.healthInsight.engine;

import com.rokiasamake.analyticsservice.healthInsight.engine.generators.*;
import com.rokiasamake.analyticsservice.healthInsight.engine.result.HealthInsightResult;
import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;
import com.rokiasamake.analyticsservice.nutrition.engine.result.NutritionAnalysisResult;
import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;
import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HealthInsightEngine {

    private final HealthScoreCalculator healthScoreCalculator;
    private final RiskLevelGenerator riskLevelGenerator;
    private final CycleInsightGenerator cycleInsightGenerator;
    private final SymptomInsightGenerator symptomInsightGenerator;
    private final NutritionInsightGenerator nutritionInsightGenerator;
    private final EmotionInsightGenerator emotionInsightGenerator;
    private final RecommendationGenerator recommendationGenerator;

    public HealthInsightResult generate(

            PredictionResponse prediction,

            StatisticsResponse statistics,

            NutritionAnalysisResponse nutrition

    ){

        Integer healthScore =
                healthScoreCalculator.calculate(

                        statistics.cycleRegularityScore(),

                        nutrition.nutritionScore(),

                        prediction.confidenceScore()

                );

        String riskLevel =
                riskLevelGenerator.generate(
                        healthScore
                );

        return HealthInsightResult.builder()

                .globalHealthScore(
                        healthScore
                )

                .riskLevel(
                        riskLevel
                )

                .cycleInsight(
                        cycleInsightGenerator.generate(

                                statistics.cycleRegularityScore(),

                                statistics.cycleVariability()

                        )
                )

                .symptomInsight(
                        symptomInsightGenerator.generate(

                                statistics.totalSymptoms(),

                                statistics.mostFrequentSymptom()

                        )
                )

                .nutritionInsight(
                        nutritionInsightGenerator.generate(

                                nutrition.nutritionScore()

                        )
                )

                .emotionInsight(
                        emotionInsightGenerator.generate(

                                statistics.dominantMood()

                        )
                )

                .generalRecommendation(
                        recommendationGenerator.generate(

                                healthScore,

                                nutrition.nutritionScore()

                        )
                )

                .build();

    }

}