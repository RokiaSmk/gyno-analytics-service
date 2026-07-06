package com.rokiasamake.analyticsservice.prediction.engine;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PredictionEngine {

    private final CycleAnalyzer cycleAnalyzer;
    private final FertilityCalculator fertilityCalculator;
    private final ConfidenceCalculator confidenceCalculator;

    public PredictionResult predict(
            LocalDate lastCycleStart,
            List<Long> cycleLengths,
            Integer averagePeriodLength,
            Boolean regularCycle) {

        double average =
                cycleAnalyzer.calculateAverageCycleLength(
                        cycleLengths);

        double variability =
                cycleAnalyzer.calculateVariability(
                        cycleLengths);

        LocalDate nextPeriod =
                fertilityCalculator.predictNextPeriod(
                        lastCycleStart,
                        average);

        LocalDate periodEnd =
                fertilityCalculator.predictPeriodEnd(
                        nextPeriod,
                        averagePeriodLength);

        LocalDate ovulation =
                fertilityCalculator.predictOvulation(
                        nextPeriod);

        return PredictionResult.builder()

                .predictedPeriodStart(nextPeriod)

                .predictedPeriodEnd(periodEnd)

                .predictedOvulationDate(ovulation)

                .fertileWindowStart(
                        fertilityCalculator.fertileWindowStart(
                                ovulation))

                .fertileWindowEnd(
                        fertilityCalculator.fertileWindowEnd(
                                ovulation))

                .averageCycleLength(average)

                .cycleVariability(variability)

                .confidenceScore(
                        confidenceCalculator.calculate(
                                variability,
                                regularCycle))

                .build();

    }

}