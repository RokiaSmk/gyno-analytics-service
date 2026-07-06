package com.rokiasamake.analyticsservice.statistics.engine.calculators;

import com.rokiasamake.analyticsservice.client.response.EmotionJournalResponse;
import com.rokiasamake.analyticsservice.statistics.engine.result.EmotionStatisticsResult;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class EmotionStatisticsCalculator {

    public EmotionStatisticsResult calculate(
            List<EmotionJournalResponse> emotions
    ) {

        if (emotions == null || emotions.isEmpty()) {

            return EmotionStatisticsResult.builder()
                    .totalEmotionEntries(0)
                    .build();
        }

        Map<String, Long> map =
                emotions.stream()
                        .collect(Collectors.groupingBy(
                                e -> e.mood().name(),
                                Collectors.counting()));

        String dominant =
                map.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("UNKNOWN");

        return EmotionStatisticsResult.builder()

                .dominantMood(dominant)

                .happyDays(count(emotions, "HAPPY"))

                .stressedDays(count(emotions, "STRESSED"))

                .anxiousDays(count(emotions, "ANXIOUS"))

                .sadDays(count(emotions, "SAD"))

                .angryDays(count(emotions, "ANGRY"))

                .tiredDays(count(emotions, "TIRED"))

                .totalEmotionEntries(emotions.size())

                .build();

    }

    private Integer count(
            List<EmotionJournalResponse> emotions,
            String mood
    ) {

        return (int) emotions.stream()
                .filter(e ->
                        e.mood().name().equals(mood))
                .count();

    }

}