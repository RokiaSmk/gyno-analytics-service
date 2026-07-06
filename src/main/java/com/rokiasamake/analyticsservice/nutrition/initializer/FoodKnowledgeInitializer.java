package com.rokiasamake.analyticsservice.nutrition.initializer;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodOrigin;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import com.rokiasamake.analyticsservice.nutrition.initializer.data.*;
import com.rokiasamake.analyticsservice.nutrition.repository.FoodKnowledgeRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FoodKnowledgeInitializer {

    private final FoodKnowledgeRepository repository;

    @PostConstruct
    public void initialize() {

        if (repository.count() > 0) {
            return;
        }

        repository.saveAll(CerealsData.build());

        repository.saveAll(RootsTubersData.build());

        repository.saveAll(VegetablesData.build());

        repository.saveAll(FruitsData.build());

        repository.saveAll(ProteinsData.build());

        repository.saveAll(DairyData.build());

        repository.saveAll(DrinksData.build());

        repository.saveAll(AfricanMealsData.build());

        repository.saveAll(IndustrialFoodsData.build());

    }
    private FoodKnowledge food(

            String name,

            FoodCategory category,

            Integer glycemicIndex,

            boolean fiber,

            boolean protein,

            boolean antiInflammatory,

            boolean pcos,

            boolean endometriosis,

            RecommendationLevel level,

            String description,

            String recommendation,

            List<String> alternatives,

            FoodOrigin origin

    ) {

        return FoodKnowledge.builder()

                .foodName(name)

                .category(category)

                .glycemicIndex(glycemicIndex)

                .richInFiber(fiber)

                .richInProtein(protein)

                .antiInflammatory(antiInflammatory)

                .recommendedForPcos(pcos)

                .recommendedForEndometriosis(endometriosis)

                .recommendationLevel(level)

                .description(description)

                .recommendation(recommendation)

                .alternatives(alternatives)

                .origin(origin)

                .build();

    }

}
