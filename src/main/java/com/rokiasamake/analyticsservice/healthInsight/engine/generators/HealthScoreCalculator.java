package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class HealthScoreCalculator {

    public Integer calculate(
            Double cycleRegularity,
            Double nutritionScore,
            Integer confidenceScore
    ) {

        int score = 0;

        score += cycleRegularity.intValue();

        score += nutritionScore;

        score += confidenceScore;

        return Math.min(score / 3, 100);

    }

}