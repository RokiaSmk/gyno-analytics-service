package com.rokiasamake.analyticsservice.client;

import com.rokiasamake.analyticsservice.client.response.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "gyno-tracking-service")
public interface TrackingClient {

    @GetMapping("/api/v1/tracking/cycle/profile")
    ApiResponse<CycleProfileResponse> getCycleProfile(
            @RequestHeader("X-Member-Id") UUID memberId
    );

    @GetMapping("/api/v1/tracking/cycles")
    ApiResponse<List<MenstrualCycleResponse>> getCycles(
            @RequestHeader("X-Member-Id") UUID memberId
    );

    @GetMapping("/api/v1/tracking/symptoms")
    ApiResponse<List<SymptomResponse>> getSymptoms(
            @RequestHeader("X-Member-Id") UUID memberId
    );

    @GetMapping("/api/v1/tracking/emotion-journal")
    ApiResponse<List<EmotionJournalResponse>> getEmotionJournal(
            @RequestHeader("X-Member-Id") UUID memberId
    );

    @GetMapping("/api/v1/tracking/food-journal")
    ApiResponse<List<FoodJournalResponse>> getFoodJournal(
            @RequestHeader("X-Member-Id") UUID memberId
    );

}