package com.rokiasamake.analyticsservice.statistics.engine.result;

import lombok.Builder;

@Builder
public record EmotionStatisticsResult(

        String dominantMood,

        Integer happyDays,

        Integer stressedDays,

        Integer anxiousDays,

        Integer sadDays,

        Integer angryDays,

        Integer tiredDays,

        Integer totalEmotionEntries

) {}