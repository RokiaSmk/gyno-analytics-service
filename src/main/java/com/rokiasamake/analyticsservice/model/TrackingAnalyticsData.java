package com.rokiasamake.analyticsservice.model;

import com.rokiasamake.analyticsservice.client.response.CycleProfileResponse;
import com.rokiasamake.analyticsservice.client.response.EmotionJournalResponse;
import com.rokiasamake.analyticsservice.client.response.FoodJournalResponse;
import com.rokiasamake.analyticsservice.client.response.MenstrualCycleResponse;
import com.rokiasamake.analyticsservice.client.response.SymptomResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record TrackingAnalyticsData(

        CycleProfileResponse profile,

        List<MenstrualCycleResponse> cycles,

        List<SymptomResponse> symptoms,

        List<EmotionJournalResponse> emotions,

        List<FoodJournalResponse> meals,

        List<FoodJournalResponse> foods


) {
}