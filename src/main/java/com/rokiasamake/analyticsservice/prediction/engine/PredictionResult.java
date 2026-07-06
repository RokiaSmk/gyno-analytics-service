package com.rokiasamake.analyticsservice.prediction.engine;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record PredictionResult(

        LocalDate predictedPeriodStart,

        LocalDate predictedPeriodEnd,

        LocalDate predictedOvulationDate,

        LocalDate fertileWindowStart,

        LocalDate fertileWindowEnd,

        Double averageCycleLength,

        Double cycleVariability,

        Integer confidenceScore

) {
}