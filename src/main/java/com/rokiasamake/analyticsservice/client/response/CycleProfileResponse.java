package com.rokiasamake.analyticsservice.client.response;

import java.util.UUID;

public record CycleProfileResponse(

        UUID memberId,

        Integer averageCycleLength,

        Integer averagePeriodLength,

        Boolean regularCycle

) {
}