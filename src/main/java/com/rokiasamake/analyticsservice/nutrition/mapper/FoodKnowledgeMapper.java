package com.rokiasamake.analyticsservice.nutrition.mapper;

import com.rokiasamake.analyticsservice.nutrition.dto.response.FoodKnowledgeResponse;
import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FoodKnowledgeMapper {

    FoodKnowledgeResponse toResponse(
            FoodKnowledge entity
    );

}