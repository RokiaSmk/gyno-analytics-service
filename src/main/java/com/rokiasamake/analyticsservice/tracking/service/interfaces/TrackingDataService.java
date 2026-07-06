package com.rokiasamake.analyticsservice.tracking.service.interfaces;

import com.rokiasamake.analyticsservice.model.TrackingAnalyticsData;

import java.util.UUID;

public interface TrackingDataService {

    TrackingAnalyticsData getTrackingData(
            UUID memberId
    );

}