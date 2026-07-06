package com.rokiasamake.analyticsservice.statistics.engine.calculators;

import com.rokiasamake.analyticsservice.client.response.SymptomResponse;
import com.rokiasamake.analyticsservice.statistics.engine.result.SymptomStatisticsResult;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class SymptomStatisticsCalculator {

    public SymptomStatisticsResult calculate(
            List<SymptomResponse> symptoms
    ) {

        if (symptoms == null || symptoms.isEmpty()) {

            return SymptomStatisticsResult.builder()
                    .averageSymptomIntensity(0.0)
                    .totalSymptoms(0)
                    .build();
        }

        Map<String, Long> frequency =
                symptoms.stream()
                        .collect(Collectors.groupingBy(
                                s -> s.symptomType().name(),
                                Collectors.counting()
                        ));

        String dominant =
                frequency.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("NONE");

        double averageIntensity =
                symptoms.stream()
                        .mapToInt(s -> s.intensity().ordinal() + 1)
                        .average()
                        .orElse(0);

        return SymptomStatisticsResult.builder()

                .mostFrequentSymptom(dominant)

                .averageSymptomIntensity(averageIntensity)

                .pelvicPainCount(count(symptoms, "PELVIC_PAIN"))

                .bloatingCount(count(symptoms, "BLOATING"))

                .fatigueCount(count(symptoms, "FATIGUE"))

                .acneCount(count(symptoms, "ACNE"))

                .migraineCount(count(symptoms, "MIGRAINE"))

                .nauseaCount(count(symptoms, "NAUSEA"))

                .spottingCount(count(symptoms, "SPOTTING"))

                .backPainCount(count(symptoms, "BACK_PAIN"))

                .breastPainCount(count(symptoms, "BREAST_PAIN"))

                .totalSymptoms(symptoms.size())

                .build();

    }

    private Integer count(
            List<SymptomResponse> symptoms,
            String type
    ) {

        return (int) symptoms.stream()
                .filter(s ->
                        s.symptomType().name().equals(type))
                .count();

    }

}