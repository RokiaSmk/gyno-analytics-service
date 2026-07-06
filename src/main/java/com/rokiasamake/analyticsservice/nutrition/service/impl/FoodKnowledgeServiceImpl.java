package com.rokiasamake.analyticsservice.nutrition.service.impl;

import com.rokiasamake.analyticsservice.nutrition.dto.response.FoodKnowledgeResponse;
import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import com.rokiasamake.analyticsservice.nutrition.exception.FoodKnowledgeNotFoundException;
import com.rokiasamake.analyticsservice.nutrition.mapper.FoodKnowledgeMapper;
import com.rokiasamake.analyticsservice.nutrition.repository.FoodKnowledgeRepository;
import com.rokiasamake.analyticsservice.nutrition.service.interfaces.FoodKnowledgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodKnowledgeServiceImpl
        implements FoodKnowledgeService {

    private final FoodKnowledgeRepository repository;

    private final FoodKnowledgeMapper mapper;

    @Override
    public FoodKnowledgeResponse getFood(
            String foodName) {

        FoodKnowledge food =
                repository.findByFoodNameIgnoreCase(foodName)
                        .orElseThrow(() ->
                                new FoodKnowledgeNotFoundException(
                                        "Aliment introuvable."
                                ));

        return mapper.toResponse(food);

    }

    @Override
    public List<FoodKnowledgeResponse> getAllFoods() {

        return repository.findAllByOrderByFoodNameAsc()
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public List<FoodKnowledgeResponse> searchFoods(
            String keyword) {

        return repository
                .findByFoodNameContainingIgnoreCaseOrderByFoodNameAsc(keyword)
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public List<FoodKnowledgeResponse> getFoodsByCategory(
            FoodCategory category) {

        return repository.findByCategoryOrderByFoodNameAsc(category)
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public List<FoodKnowledgeResponse> getFoodsByRecommendation(
            RecommendationLevel recommendationLevel) {

        return repository.findByRecommendationLevel(recommendationLevel)
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

}