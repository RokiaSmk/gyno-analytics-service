package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class VegetablesData {

    private VegetablesData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Épinards",
                        FoodCategory.LEGUME,
                        15,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riches en fer et en magnésium.",
                        "À intégrer régulièrement dans l'alimentation.",
                        List.of("Chou"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Gombo",
                        FoodCategory.LEGUME,
                        20,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en fibres.",
                        "Excellent pour la digestion.",
                        List.of(),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Tomate",
                        FoodCategory.LEGUME,
                        15,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Riche en lycopène.",
                        "Excellent aliment anti-inflammatoire.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Concombre",
                        FoodCategory.LEGUME,
                        15,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très hydratant.",
                        "À privilégier dans les salades.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Carotte",
                        FoodCategory.LEGUME,
                        39,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Excellente source de bêta-carotène.",
                        "Très bon choix quotidien.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Chou",
                        FoodCategory.LEGUME,
                        15,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Riche en vitamines et fibres.",
                        "À intégrer plusieurs fois par semaine.",
                        List.of("Épinards"),
                        FoodOrigin.BOTH
                )

        );

    }

}