package com.rokiasamake.analyticsservice.statistics.engine.result;

import lombok.Builder;

@Builder
public record SymptomStatisticsResult(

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

        Integer totalSymptoms

) {}