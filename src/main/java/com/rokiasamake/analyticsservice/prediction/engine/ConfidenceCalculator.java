package com.rokiasamake.analyticsservice.prediction.engine;

import org.springframework.stereotype.Component;

@Component
public class ConfidenceCalculator {

    public int calculate(
            double variability,
            Boolean regularCycle) {

        int score = 100;

        if (Boolean.FALSE.equals(regularCycle)) {

            score -= 10;

        }

        if (variability <= 2) {

            score -= 2;

        } else if (variability <= 5) {

            score -= 8;

        } else if (variability <= 8) {

            score -= 15;

        } else {

            score -= 30;

        }

        return Math.max(score, 50);

    }

}