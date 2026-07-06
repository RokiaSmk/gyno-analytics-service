package com.rokiasamake.analyticsservice.tracking.service.impl;

import com.rokiasamake.analyticsservice.client.TrackingClient;
import com.rokiasamake.analyticsservice.model.TrackingAnalyticsData;
import com.rokiasamake.analyticsservice.tracking.service.interfaces.TrackingDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrackingDataServiceImpl
        implements TrackingDataService {

    private final TrackingClient trackingClient;

    @Override
    public TrackingAnalyticsData getTrackingData(
            UUID memberId) {

        return TrackingAnalyticsData.builder()

                .profile(
                        trackingClient
                                .getCycleProfile(memberId)
                                .data())

                .cycles(
                        trackingClient
                                .getCycles(memberId)
                                .data())

                .symptoms(
                        trackingClient
                                .getSymptoms(memberId)
                                .data())

                .emotions(
                        trackingClient
                                .getEmotionJournal(memberId)
                                .data())

                .foods(
                        trackingClient
                                .getFoodJournal(memberId)
                                .data())

                .build();

    }

}