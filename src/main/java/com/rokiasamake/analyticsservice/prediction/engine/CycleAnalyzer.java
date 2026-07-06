package com.rokiasamake.analyticsservice.prediction.engine;

import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class CycleAnalyzer {

    public double calculateAverageCycleLength(List<Long> cycleLengths) {

        return cycleLengths.stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(28);

    }

    public double calculateVariability(List<Long> cycleLengths) {

        double average = calculateAverageCycleLength(cycleLengths);

        double variance = cycleLengths.stream()

                .mapToDouble(length ->
                        Math.pow(length - average, 2))

                .average()

                .orElse(0);

        return Math.sqrt(variance);

    }

}