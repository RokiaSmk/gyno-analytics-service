package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class IndustrialFoodsData {

    private IndustrialFoodsData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Chips",
                        FoodCategory.FAST_FOOD,
                        75,
                        false,
                        false,
                        false,
                        false,
                        false,
                        RecommendationLevel.AVOID,
                        "Produit industriel riche en sel et en matières grasses.",
                        "À éviter autant que possible.",
                        List.of("Amandes"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Biscuits sucrés",
                        FoodCategory.SWEET,
                        82,
                        false,
                        false,
                        false,
                        false,
                        false,
                        RecommendationLevel.AVOID,
                        "Très riches en sucres rapides.",
                        "Préférer un fruit frais.",
                        List.of("Pomme","Orange"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Bonbons",
                        FoodCategory.SWEET,
                        99,
                        false,
                        false,
                        false,
                        false,
                        false,
                        RecommendationLevel.AVOID,
                        "Apport important en sucre sans intérêt nutritionnel.",
                        "Limiter au maximum.",
                        List.of("Fruits"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Nutella",
                        FoodCategory.SWEET,
                        70,
                        false,
                        false,
                        false,
                        false,
                        false,
                        RecommendationLevel.LIMIT,
                        "Très riche en sucre et en matières grasses.",
                        "À consommer exceptionnellement.",
                        List.of("Purée d'arachide naturelle"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Pizza",
                        FoodCategory.FAST_FOOD,
                        80,
                        false,
                        true,
                        false,
                        false,
                        false,
                        RecommendationLevel.LIMIT,
                        "Plat riche en calories et en sel.",
                        "À réserver pour des occasions ponctuelles.",
                        List.of("Yassa maison"),
                        FoodOrigin.INTERNATIONAL
                ),

                FoodFactory.create(
                        "Hamburger",
                        FoodCategory.FAST_FOOD,
                        82,
                        false,
                        true,
                        false,
                        false,
                        false,
                        RecommendationLevel.AVOID,
                        "Très riche en calories.",
                        "Limiter fortement.",
                        List.of("Sandwich au poulet grillé"),
                        FoodOrigin.INTERNATIONAL
                )

        );

    }

}