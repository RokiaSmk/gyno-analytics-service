package com.rokiasamake.analyticsservice.healthInsight.mapper;

import com.rokiasamake.analyticsservice.healthInsight.dto.response.HealthInsightResponse;
import com.rokiasamake.analyticsservice.healthInsight.entity.HealthInsight;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HealthInsightMapper {

    HealthInsightResponse toResponse(
            HealthInsight insight
    );

}