package com.rokiasamake.analyticsservice.statistics.engine;

import com.rokiasamake.analyticsservice.client.response.*;
import com.rokiasamake.analyticsservice.statistics.engine.calculators.*;
import com.rokiasamake.analyticsservice.statistics.engine.result.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StatisticsEngine {

    private final CycleStatisticsCalculator cycleCalculator;
    private final SymptomStatisticsCalculator symptomCalculator;
    private final EmotionStatisticsCalculator emotionCalculator;
    private final FoodStatisticsCalculator foodCalculator;

    public StatisticsResult calculate(

            List<MenstrualCycleResponse> cycles,

            List<SymptomResponse> symptoms,

            List<EmotionJournalResponse> emotions,

            List<FoodJournalResponse> meals

    ) {

        CycleStatisticsResult cycleResult =
                cycleCalculator.calculate(cycles);

        SymptomStatisticsResult symptomResult =
                symptomCalculator.calculate(symptoms);

        EmotionStatisticsResult emotionResult =
                emotionCalculator.calculate(emotions);

        FoodStatisticsResult foodResult =
                foodCalculator.calculate(meals);

        return StatisticsResult.builder()

                .cycleStatistics(cycleResult)

                .symptomStatistics(symptomResult)

                .emotionStatistics(emotionResult)

                .foodStatistics(foodResult)

                .build();

    }

}