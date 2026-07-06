package com.rokiasamake.analyticsservice.statistics.engine.result;

import lombok.Builder;

@Builder
public record FoodStatisticsResult(

        String dominantMealType,

        Integer breakfastCount,

        Integer lunchCount,

        Integer dinnerCount,

        Integer snackCount,

        Integer totalMeals

) {}