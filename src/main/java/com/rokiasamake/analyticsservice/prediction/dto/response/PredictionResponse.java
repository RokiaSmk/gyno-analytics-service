package com.rokiasamake.analyticsservice.prediction.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record PredictionResponse(

        UUID id,

        LocalDate predictedPeriodStart,

        LocalDate predictedPeriodEnd,

        LocalDate predictedOvulationDate,

        LocalDate fertileWindowStart,

        LocalDate fertileWindowEnd,

        Integer confidenceScore,

        Double averageCycleLength,

        Double cycleVariability,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}