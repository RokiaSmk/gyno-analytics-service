package com.rokiasamake.analyticsservice.prediction.mapper;

import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;
import com.rokiasamake.analyticsservice.prediction.entity.Prediction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PredictionMapper {

    PredictionResponse toResponse(
            Prediction prediction
    );

}