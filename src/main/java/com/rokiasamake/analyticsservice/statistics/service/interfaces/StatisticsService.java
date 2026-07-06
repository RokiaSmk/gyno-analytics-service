package com.rokiasamake.analyticsservice.statistics.service.interfaces;

import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;

import java.util.UUID;

public interface StatisticsService {

    StatisticsResponse generateStatistics(
            UUID memberId
    );

    StatisticsResponse getLatestStatistics(
            UUID memberId
    );

}