package com.rokiasamake.analyticsservice.healthInsight.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record HealthInsightResponse(

        UUID id,

        Integer globalHealthScore,

        String riskLevel,

        String cycleInsight,

        String symptomInsight,

        String nutritionInsight,

        String emotionInsight,

        String generalRecommendation,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}