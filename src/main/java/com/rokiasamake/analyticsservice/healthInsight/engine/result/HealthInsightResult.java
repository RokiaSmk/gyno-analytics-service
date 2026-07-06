package com.rokiasamake.analyticsservice.healthInsight.engine.result;

import lombok.Builder;

@Builder
public record HealthInsightResult(

        Integer globalHealthScore,

        String riskLevel,

        String cycleInsight,

        String symptomInsight,

        String nutritionInsight,

        String emotionInsight,

        String generalRecommendation

) {
}