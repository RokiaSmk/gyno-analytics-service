package com.rokiasamake.analyticsservice.statistics.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record StatisticsResponse(

        UUID id,

        // Cycle
        Double averageCycleLength,
        Double averagePeriodLength,
        Double cycleVariability,
        Double cycleRegularityScore,
        Integer shortestCycle,
        Integer longestCycle,
        Integer totalCycles,

        // Symptômes
        String mostFrequentSymptom,
        Double averageSymptomIntensity,
        Integer pelvicPainCount,
        Integer bloatingCount,
        Integer fatigueCount,
        Integer acneCount,
        Integer migraineCount,
        Integer nauseaCount,
        Integer spottingCount,
        Integer backPainCount,
        Integer breastPainCount,
        Integer totalSymptoms,

        // Emotions
        String dominantMood,
        Integer happyDays,
        Integer stressedDays,
        Integer anxiousDays,
        Integer sadDays,
        Integer angryDays,
        Integer tiredDays,
        Integer totalEmotionEntries,

        // Nutrition
        String dominantMealType,
        Integer breakfastCount,
        Integer lunchCount,
        Integer dinnerCount,
        Integer snackCount,

        Integer totalMeals,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}