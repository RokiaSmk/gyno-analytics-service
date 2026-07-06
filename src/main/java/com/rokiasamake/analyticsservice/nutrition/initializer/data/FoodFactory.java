package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class FoodFactory {

    private FoodFactory() {
    }

    public static FoodKnowledge create(

            String foodName,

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

                .foodName(foodName)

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