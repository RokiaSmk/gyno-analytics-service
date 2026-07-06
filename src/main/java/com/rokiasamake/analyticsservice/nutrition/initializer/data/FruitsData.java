package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class FruitsData {

    private FruitsData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Pomme",
                        FoodCategory.FRUIT,
                        36,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Fruit riche en fibres.",
                        "Très bon encas.",
                        List.of("Poire"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Orange",
                        FoodCategory.FRUIT,
                        43,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en vitamine C.",
                        "À privilégier entière plutôt qu'en jus.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Mangue",
                        FoodCategory.FRUIT,
                        51,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Fruit tropical riche en vitamines.",
                        "À consommer avec modération.",
                        List.of(),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Papaye",
                        FoodCategory.FRUIT,
                        42,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Favorise la digestion.",
                        "Excellent fruit après les repas.",
                        List.of(),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Banane",
                        FoodCategory.FRUIT,
                        52,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Bonne source de potassium.",
                        "Une banane suffit généralement comme portion.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Pastèque",
                        FoodCategory.FRUIT,
                        72,
                        false,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Très hydratante mais à indice glycémique élevé.",
                        "À consommer en quantité raisonnable.",
                        List.of(),
                        FoodOrigin.BOTH
                )

        );

    }

}