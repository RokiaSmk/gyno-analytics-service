package com.rokiasamake.analyticsservice.statistics.engine.result;

import lombok.Builder;

@Builder
public record CycleStatisticsResult(

        Double averageCycleLength,

        Double averagePeriodLength,

        Double cycleVariability,

        Double cycleRegularityScore,

        Integer shortestCycle,

        Integer longestCycle,

        Integer totalCycles

) {}