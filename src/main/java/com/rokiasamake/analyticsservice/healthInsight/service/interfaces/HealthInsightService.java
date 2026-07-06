package com.rokiasamake.analyticsservice.healthInsight.service.interfaces;

import com.rokiasamake.analyticsservice.healthInsight.dto.response.HealthInsightResponse;

import java.util.UUID;

public interface HealthInsightService {

    HealthInsightResponse generateHealthInsight(
            UUID memberId
    );

    HealthInsightResponse getLatestHealthInsight(
            UUID memberId
    );

}