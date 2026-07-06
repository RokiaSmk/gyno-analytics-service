package com.rokiasamake.analyticsservice.client.response;

import com.rokiasamake.analyticsservice.client.response.enums.CycleStatus;
import com.rokiasamake.analyticsservice.client.response.enums.FlowIntensity;

import java.time.LocalDate;
import java.util.UUID;

public record MenstrualCycleResponse(

        UUID id,

        LocalDate startDate,

        LocalDate endDate,

        Integer actualPeriodLength,

        FlowIntensity flowIntensity,

        CycleStatus status

) {
}
