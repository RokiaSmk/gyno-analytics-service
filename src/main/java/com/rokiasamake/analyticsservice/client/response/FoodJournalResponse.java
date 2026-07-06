package com.rokiasamake.analyticsservice.client.response;

import com.rokiasamake.analyticsservice.client.response.enums.MealType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record FoodJournalResponse(

        UUID id,

        UUID cycleId,

        MealType mealType,

        List<UUID> foodIds,

        LocalDate mealDate,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}