package com.rokiasamake.analyticsservice.prediction.engine;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class FertilityCalculator {

    public LocalDate predictNextPeriod(
            LocalDate lastCycleStart,
            double averageCycleLength) {

        return lastCycleStart.plusDays(
                Math.round(averageCycleLength));

    }

    public LocalDate predictPeriodEnd(
            LocalDate predictedStart,
            Integer averagePeriodLength) {

        return predictedStart.plusDays(
                averagePeriodLength - 1);

    }

    public LocalDate predictOvulation(
            LocalDate predictedStart) {

        return predictedStart.minusDays(14);

    }

    public LocalDate fertileWindowStart(
            LocalDate ovulation) {

        return ovulation.minusDays(5);

    }

    public LocalDate fertileWindowEnd(
            LocalDate ovulation) {

        return ovulation.plusDays(1);

    }

}