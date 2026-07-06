package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class AfricanMealsData {

    private AfricanMealsData(){}

    public static List<FoodKnowledge> build(){

        return List.of(

                FoodFactory.create(
                        "Thiéboudienne",
                        FoodCategory.LOCAL_DISH,
                        70,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Plat sénégalais composé de poisson, légumes et riz.",
                        "Augmenter la quantité de légumes et réduire légèrement le riz.",
                        List.of("Fonio au poisson"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Yassa Poulet",
                        FoodCategory.LOCAL_DISH,
                        55,
                        false,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Poulet mariné aux oignons et citron.",
                        "Très bon choix avec une portion modérée de riz.",
                        List.of("Yassa poisson"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Mafé",
                        FoodCategory.LOCAL_DISH,
                        58,
                        true,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Sauce à base d'arachide.",
                        "Attention aux portions car le plat est énergétique.",
                        List.of("Sauce gombo"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Domoda",
                        FoodCategory.LOCAL_DISH,
                        60,
                        true,
                        true,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Plat gambien à base d'arachide.",
                        "Limiter la quantité de sauce.",
                        List.of("Sauce feuille"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Garba",
                        FoodCategory.LOCAL_DISH,
                        75,
                        false,
                        true,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Attiéké accompagné de poisson frit.",
                        "Préférer le poisson grillé et davantage de crudités.",
                        List.of("Attiéké poisson grillé"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Riz gras",
                        FoodCategory.LOCAL_DISH,
                        72,
                        false,
                        true,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Plat populaire en Afrique de l'Ouest.",
                        "Réduire la portion de riz et ajouter des légumes.",
                        List.of("Fonio aux légumes"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Sauce Gombo",
                        FoodCategory.LOCAL_DISH,
                        30,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en fibres.",
                        "Excellent accompagnement.",
                        List.of(),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Sauce Feuille",
                        FoodCategory.LOCAL_DISH,
                        28,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en micronutriments.",
                        "Excellent choix nutritionnel.",
                        List.of("Sauce Gombo"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Tô",
                        FoodCategory.LOCAL_DISH,
                        58,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Préparation traditionnelle à base de céréales.",
                        "À accompagner de sauces riches en légumes.",
                        List.of("Fonio"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Foufou",
                        FoodCategory.LOCAL_DISH,
                        72,
                        false,
                        false,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Préparation traditionnelle riche en glucides.",
                        "À consommer avec beaucoup de légumes et une protéine.",
                        List.of("Tô"),
                        FoodOrigin.AFRICAN
                )

        );

    }

}