package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class ProteinsData {

    private ProteinsData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Poulet",
                        FoodCategory.PROTEIN,
                        0,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Excellente source de protéines maigres.",
                        "À privilégier grillé ou rôti.",
                        List.of("Dinde","Poisson"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Poisson",
                        FoodCategory.PROTEIN,
                        0,
                        false,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en protéines et en oméga-3.",
                        "À consommer plusieurs fois par semaine.",
                        List.of("Sardine"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Sardine",
                        FoodCategory.PROTEIN,
                        0,
                        false,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en calcium et oméga-3.",
                        "Excellent choix pour le SOPK.",
                        List.of("Maquereau"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Haricots",
                        FoodCategory.PROTEIN,
                        35,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Protéine végétale très riche en fibres.",
                        "Très bon choix pour améliorer la satiété.",
                        List.of("Lentilles","Pois chiches"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Lentilles",
                        FoodCategory.PROTEIN,
                        32,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Excellente protéine végétale.",
                        "Très recommandées pour le SOPK.",
                        List.of("Haricots"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Œufs",
                        FoodCategory.PROTEIN,
                        0,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très bonne source de protéines.",
                        "À intégrer avec modération selon les besoins.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Viande rouge",
                        FoodCategory.PROTEIN,
                        0,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Bonne source de fer.",
                        "Limiter la fréquence de consommation.",
                        List.of("Poulet"),
                        FoodOrigin.BOTH
                )

        );

    }

}