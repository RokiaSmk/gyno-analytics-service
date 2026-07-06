package com.rokiasamake.analyticsservice.nutrition.repository;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FoodKnowledgeRepository
        extends JpaRepository<FoodKnowledge, UUID> {

    Optional<FoodKnowledge> findByFoodNameIgnoreCase(
            String foodName
    );

    List<FoodKnowledge> findByRecommendationLevel(
            RecommendationLevel recommendationLevel
    );

    List<FoodKnowledge> findByCategoryOrderByFoodNameAsc(
            com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory category
    );

    List<FoodKnowledge> findByFoodNameContainingIgnoreCaseOrderByFoodNameAsc(
            String keyword
    );

    List<FoodKnowledge> findAllByOrderByFoodNameAsc();

}