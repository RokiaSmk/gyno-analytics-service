package com.rokiasamake.analyticsservice.statistics.service.impl;

import com.rokiasamake.analyticsservice.model.TrackingAnalyticsData;
import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;
import com.rokiasamake.analyticsservice.statistics.engine.StatisticsEngine;
import com.rokiasamake.analyticsservice.statistics.engine.result.StatisticsResult;
import com.rokiasamake.analyticsservice.statistics.entity.Statistics;
import com.rokiasamake.analyticsservice.statistics.exception.StatisticsNotFoundException;
import com.rokiasamake.analyticsservice.statistics.mapper.StatisticsMapper;
import com.rokiasamake.analyticsservice.statistics.repository.StatisticsRepository;
import com.rokiasamake.analyticsservice.statistics.service.interfaces.StatisticsService;
import com.rokiasamake.analyticsservice.tracking.service.interfaces.TrackingDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl
        implements StatisticsService {

    private final StatisticsRepository repository;

    private final StatisticsMapper mapper;

    private final StatisticsEngine statisticsEngine;

    private final TrackingDataService trackingDataService;

    @Override
    public StatisticsResponse generateStatistics(
            UUID memberId) {

        TrackingAnalyticsData tracking =
                trackingDataService.getTrackingData(memberId);

        StatisticsResult result =
                statisticsEngine.calculate(

                        tracking.cycles(),

                        tracking.symptoms(),

                        tracking.emotions(),

                        tracking.foods()

                );

        Statistics statistics =
                repository.findByMemberId(memberId)
                        .orElseGet(Statistics::new);

        statistics.setMemberId(memberId);


         // Cycle

        statistics.setAverageCycleLength(
                result.cycleStatistics().averageCycleLength());

        statistics.setAveragePeriodLength(
                result.cycleStatistics().averagePeriodLength());

        statistics.setCycleVariability(
                result.cycleStatistics().cycleVariability());

        statistics.setCycleRegularityScore(
                result.cycleStatistics().cycleRegularityScore());

        statistics.setShortestCycle(
                result.cycleStatistics().shortestCycle());

        statistics.setLongestCycle(
                result.cycleStatistics().longestCycle());

        statistics.setTotalCycles(
                result.cycleStatistics().totalCycles());

        // Symptoms

        statistics.setMostFrequentSymptom(
                result.symptomStatistics().mostFrequentSymptom());

        statistics.setAverageSymptomIntensity(
                result.symptomStatistics().averageSymptomIntensity());

        statistics.setPelvicPainCount(
                result.symptomStatistics().pelvicPainCount());

        statistics.setBloatingCount(
                result.symptomStatistics().bloatingCount());

        statistics.setFatigueCount(
                result.symptomStatistics().fatigueCount());

        statistics.setAcneCount(
                result.symptomStatistics().acneCount());

        statistics.setMigraineCount(
                result.symptomStatistics().migraineCount());

        statistics.setNauseaCount(
                result.symptomStatistics().nauseaCount());

        statistics.setSpottingCount(
                result.symptomStatistics().spottingCount());

        statistics.setBackPainCount(
                result.symptomStatistics().backPainCount());

        statistics.setBreastPainCount(
                result.symptomStatistics().breastPainCount());

        statistics.setTotalSymptoms(
                result.symptomStatistics().totalSymptoms());

        // Emotions

        statistics.setDominantMood(
                result.emotionStatistics().dominantMood());

        statistics.setHappyDays(
                result.emotionStatistics().happyDays());

        statistics.setStressedDays(
                result.emotionStatistics().stressedDays());

        statistics.setAnxiousDays(
                result.emotionStatistics().anxiousDays());

        statistics.setSadDays(
                result.emotionStatistics().sadDays());

        statistics.setAngryDays(
                result.emotionStatistics().angryDays());

        statistics.setTiredDays(
                result.emotionStatistics().tiredDays());

        statistics.setTotalEmotionEntries(
                result.emotionStatistics().totalEmotionEntries());

        // Food

        statistics.setDominantMealType(
                result.foodStatistics().dominantMealType());

        statistics.setBreakfastCount(
                result.foodStatistics().breakfastCount());

        statistics.setLunchCount(
                result.foodStatistics().lunchCount());

        statistics.setDinnerCount(
                result.foodStatistics().dinnerCount());

        statistics.setSnackCount(
                result.foodStatistics().snackCount());

        statistics.setTotalMeals(
                result.foodStatistics().totalMeals());

        Statistics saved =
                repository.save(statistics);

        return mapper.toResponse(saved);

    }

    @Override
    public StatisticsResponse getLatestStatistics(
            UUID memberId) {

        Statistics statistics =
                repository.findByMemberId(memberId)
                        .orElseThrow(() ->
                                new StatisticsNotFoundException(
                                        "Aucune statistique disponible."
                                ));

        return mapper.toResponse(statistics);

    }

}