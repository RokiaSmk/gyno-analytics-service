package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class DrinksData {

    private DrinksData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Eau",
                        FoodCategory.BEVERAGE,
                        0,
                        false,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Boisson essentielle.",
                        "Boire entre 1,5 et 2 litres par jour.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Bissap sans sucre",
                        FoodCategory.BEVERAGE,
                        15,
                        false,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Boisson traditionnelle riche en antioxydants.",
                        "Préférer sans sucre ajouté.",
                        List.of("Infusion"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Thé vert",
                        FoodCategory.BEVERAGE,
                        0,
                        false,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Riche en antioxydants.",
                        "Peut être consommé quotidiennement.",
                        List.of(),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Jus d'orange industriel",
                        FoodCategory.BEVERAGE,
                        65,
                        false,
                        false,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Souvent riche en sucres ajoutés.",
                        "Préférer une orange entière.",
                        List.of("Orange"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Soda",
                        FoodCategory.BEVERAGE,
                        95,
                        false,
                        false,
                        false,
                        false,
                        false,
                        RecommendationLevel.AVOID,
                        "Très riche en sucre.",
                        "À éviter autant que possible.",
                        List.of("Eau","Bissap sans sucre"),
                        FoodOrigin.BOTH
                )

        );

    }

}