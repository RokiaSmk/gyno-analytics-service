package com.rokiasamake.analyticsservice.prediction.service.impl;

import com.rokiasamake.analyticsservice.client.response.CycleProfileResponse;
import com.rokiasamake.analyticsservice.client.response.MenstrualCycleResponse;
import com.rokiasamake.analyticsservice.model.TrackingAnalyticsData;
import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;
import com.rokiasamake.analyticsservice.prediction.engine.PredictionEngine;
import com.rokiasamake.analyticsservice.prediction.engine.PredictionResult;
import com.rokiasamake.analyticsservice.prediction.entity.Prediction;
import com.rokiasamake.analyticsservice.prediction.exception.NotEnoughCycleDataException;
import com.rokiasamake.analyticsservice.prediction.exception.PredictionNotFoundException;
import com.rokiasamake.analyticsservice.prediction.mapper.PredictionMapper;
import com.rokiasamake.analyticsservice.prediction.repository.PredictionRepository;
import com.rokiasamake.analyticsservice.prediction.service.interfaces.PredictionService;
import com.rokiasamake.analyticsservice.tracking.service.interfaces.TrackingDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PredictionServiceImpl implements PredictionService {

    private static final int MIN_REQUIRED_CYCLES = 3;

    private final PredictionRepository repository;
    private final PredictionMapper mapper;
    private final TrackingDataService trackingDataService;
    private final PredictionEngine predictionEngine;

    @Override
    public PredictionResponse generatePrediction(UUID memberId) {

        TrackingAnalyticsData data =
                trackingDataService.getTrackingData(memberId);

        CycleProfileResponse profile = data.profile();

        List<MenstrualCycleResponse> cycles = data.cycles();

        if (cycles.size() < MIN_REQUIRED_CYCLES) {
            throw new NotEnoughCycleDataException(
                    "Au moins trois cycles sont nécessaires pour générer une prédiction fiable."
            );
        }

        List<MenstrualCycleResponse> sortedCycles = cycles.stream()
                .sorted(Comparator.comparing(MenstrualCycleResponse::startDate))
                .toList();

        List<Long> cycleLengths =
                extractCycleLengths(sortedCycles);

        MenstrualCycleResponse lastCycle =
                sortedCycles.get(sortedCycles.size() - 1);

        PredictionResult result =
                predictionEngine.predict(
                        lastCycle.startDate(),
                        cycleLengths,
                        profile.averagePeriodLength(),
                        profile.regularCycle()
                );

        Prediction prediction = repository
                .findByMemberId(memberId)
                .orElseGet(Prediction::new);

        prediction.setMemberId(memberId);
        prediction.setPredictedPeriodStart(result.predictedPeriodStart());
        prediction.setPredictedPeriodEnd(result.predictedPeriodEnd());
        prediction.setPredictedOvulationDate(result.predictedOvulationDate());
        prediction.setFertileWindowStart(result.fertileWindowStart());
        prediction.setFertileWindowEnd(result.fertileWindowEnd());
        prediction.setAverageCycleLength(result.averageCycleLength());
        prediction.setCycleVariability(result.cycleVariability());
        prediction.setConfidenceScore(result.confidenceScore());

        Prediction savedPrediction =
                repository.save(prediction);

        return mapper.toResponse(savedPrediction);

    }

    @Override
    public PredictionResponse getLatestPrediction(
            UUID memberId) {

        Prediction prediction = repository
                .findByMemberId(memberId)
                .orElseThrow(() ->
                        new PredictionNotFoundException(
                                "Aucune prédiction disponible."
                        ));

        return mapper.toResponse(prediction);

    }

    private List<Long> extractCycleLengths(
            List<MenstrualCycleResponse> cycles) {

        if (cycles.size() < 2) {
            return List.of();
        }

        return java.util.stream.IntStream
                .range(1, cycles.size())
                .mapToObj(i ->
                        ChronoUnit.DAYS.between(
                                cycles.get(i - 1).startDate(),
                                cycles.get(i).startDate()
                        ))
                .toList();

    }

}