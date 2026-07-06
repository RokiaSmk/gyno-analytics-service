package com.rokiasamake.analyticsservice.nutrition.mapper;

import com.rokiasamake.analyticsservice.nutrition.dto.response.NutritionAnalysisResponse;
import com.rokiasamake.analyticsservice.nutrition.engine.result.NutritionAnalysisResult;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NutritionAnalysisMapper {

    NutritionAnalysisResponse toResponse(
            NutritionAnalysisResult result
    );

}