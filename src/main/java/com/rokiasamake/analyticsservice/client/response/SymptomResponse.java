package com.rokiasamake.analyticsservice.client.response;

import com.rokiasamake.analyticsservice.client.response.enums.SymptomIntensity;
import com.rokiasamake.analyticsservice.client.response.enums.SymptomType;

import java.time.LocalDateTime;
import java.util.UUID;

public record SymptomResponse(

        UUID id,

        UUID cycleId,

        SymptomType symptomType,

        SymptomIntensity intensity,

        String note,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}