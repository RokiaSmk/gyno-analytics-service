package com.rokiasamake.analyticsservice.statistics.engine.result;

import lombok.Builder;

@Builder
public record StatisticsResult(

        CycleStatisticsResult cycleStatistics,

        SymptomStatisticsResult symptomStatistics,

        EmotionStatisticsResult emotionStatistics,

        FoodStatisticsResult foodStatistics

) {
}