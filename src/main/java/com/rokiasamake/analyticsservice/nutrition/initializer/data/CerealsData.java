package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class CerealsData {

    private CerealsData() {
    }

    public static List<FoodKnowledge> build() {

        return List.of(

                FoodFactory.create(
                        "Fonio",
                        FoodCategory.CEREAL,
                        45,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Céréale africaine riche en fibres.",
                        "Excellent choix pour les femmes atteintes de SOPK.",
                        List.of("Mil", "Sorgho"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Mil",
                        FoodCategory.CEREAL,
                        52,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en magnésium.",
                        "Alternative idéale au riz blanc.",
                        List.of("Fonio", "Sorgho"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Sorgho",
                        FoodCategory.CEREAL,
                        50,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Bonne source d'antioxydants.",
                        "Aide à maintenir une glycémie stable.",
                        List.of("Fonio"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Avoine",
                        FoodCategory.CEREAL,
                        55,
                        true,
                        true,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en bêta-glucanes.",
                        "Excellent petit-déjeuner.",
                        List.of("Fonio"),
                        FoodOrigin.INTERNATIONAL
                ),

                FoodFactory.create(
                        "Riz complet",
                        FoodCategory.CEREAL,
                        50,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Version complète du riz.",
                        "Préférable au riz blanc.",
                        List.of("Fonio"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Maïs",
                        FoodCategory.CEREAL,
                        60,
                        false,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Très courant en Afrique.",
                        "À accompagner de protéines.",
                        List.of("Fonio"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Semoule",
                        FoodCategory.CEREAL,
                        65,
                        false,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Semoule de blé raffinée.",
                        "Limiter les portions.",
                        List.of("Fonio"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Pain complet",
                        FoodCategory.CEREAL,
                        52,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Pain riche en fibres.",
                        "Préférer au pain blanc.",
                        List.of("Fonio"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Pain blanc",
                        FoodCategory.CEREAL,
                        75,
                        false,
                        false,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Pain à farine raffinée.",
                        "Préférer du pain complet.",
                        List.of("Pain complet"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Riz blanc",
                        FoodCategory.CEREAL,
                        73,
                        false,
                        false,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Riz raffiné.",
                        "À consommer avec beaucoup de légumes.",
                        List.of("Riz complet"),
                        FoodOrigin.BOTH
                )

        );

    }

}