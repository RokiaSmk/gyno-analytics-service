package com.rokiasamake.analyticsservice.prediction.service.interfaces;

import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;

import java.util.UUID;

public interface PredictionService {

    PredictionResponse generatePrediction(
            UUID memberId
    );

    PredictionResponse getLatestPrediction(
            UUID memberId
    );

}