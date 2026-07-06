package com.rokiasamake.analyticsservice.statistics.mapper;

import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;
import com.rokiasamake.analyticsservice.statistics.entity.Statistics;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StatisticsMapper {

    StatisticsResponse toResponse(
            Statistics statistics
    );

}