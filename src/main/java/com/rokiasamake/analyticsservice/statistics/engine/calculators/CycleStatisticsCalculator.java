package com.rokiasamake.analyticsservice.statistics.engine.calculators;

import com.rokiasamake.analyticsservice.client.response.MenstrualCycleResponse;
import com.rokiasamake.analyticsservice.statistics.engine.result.CycleStatisticsResult;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Component
public class CycleStatisticsCalculator {

    public CycleStatisticsResult calculate(
            List<MenstrualCycleResponse> cycles
    ) {

        if (cycles == null || cycles.isEmpty()) {

            return emptyResult();

        }

        // On ne garde que les cycles terminés
        List<MenstrualCycleResponse> completedCycles = cycles.stream()
                .filter(cycle -> cycle.actualPeriodLength() != null)
                .sorted(Comparator.comparing(MenstrualCycleResponse::startDate))
                .toList();

        if (completedCycles.size() < 2) {

            return CycleStatisticsResult.builder()
                    .averageCycleLength(0.0)
                    .averagePeriodLength(
                            completedCycles.stream()
                                    .map(MenstrualCycleResponse::actualPeriodLength)
                                    .filter(Objects::nonNull)
                                    .mapToInt(Integer::intValue)
                                    .average()
                                    .orElse(0)
                    )
                    .cycleVariability(0.0)
                    .cycleRegularityScore(0.0)
                    .shortestCycle(0)
                    .longestCycle(0)
                    .totalCycles(completedCycles.size())
                    .build();

        }

        List<Long> cycleLengths =
                java.util.stream.IntStream
                        .range(1, completedCycles.size())
                        .mapToObj(i ->
                                ChronoUnit.DAYS.between(
                                        completedCycles.get(i - 1).startDate(),
                                        completedCycles.get(i).startDate()
                                ))
                        .toList();

        double averageCycle =
                cycleLengths.stream()
                        .mapToLong(Long::longValue)
                        .average()
                        .orElse(0);

        int shortest =
                cycleLengths.stream()
                        .mapToInt(Long::intValue)
                        .min()
                        .orElse(0);

        int longest =
                cycleLengths.stream()
                        .mapToInt(Long::intValue)
                        .max()
                        .orElse(0);

        double variability = longest - shortest;

        double regularity =
                Math.max(0, 100 - (variability * 5));

        double averagePeriod =
                completedCycles.stream()
                        .map(MenstrualCycleResponse::actualPeriodLength)
                        .filter(Objects::nonNull)
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0);

        return CycleStatisticsResult.builder()
                .averageCycleLength(averageCycle)
                .averagePeriodLength(averagePeriod)
                .cycleVariability(variability)
                .cycleRegularityScore(regularity)
                .shortestCycle(shortest)
                .longestCycle(longest)
                .totalCycles(completedCycles.size())
                .build();

    }

    private CycleStatisticsResult emptyResult() {

        return CycleStatisticsResult.builder()
                .averageCycleLength(0.0)
                .averagePeriodLength(0.0)
                .cycleVariability(0.0)
                .cycleRegularityScore(0.0)
                .shortestCycle(0)
                .longestCycle(0)
                .totalCycles(0)
                .build();

    }

}