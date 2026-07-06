package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class DairyData {

    private DairyData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Yaourt nature",
                        FoodCategory.DAIRY,
                        35,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Riche en probiotiques.",
                        "Privilégier les versions sans sucre.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Lait demi-écrémé",
                        FoodCategory.DAIRY,
                        31,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Bonne source de calcium.",
                        "À adapter selon la tolérance digestive.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Fromage",
                        FoodCategory.DAIRY,
                        0,
                        false,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Riche en calcium.",
                        "À consommer en quantité raisonnable.",
                        List.of(),
                        FoodOrigin.BOTH
                )

        );

    }

}