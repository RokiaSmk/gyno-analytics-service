package com.rokiasamake.analyticsservice.nutrition.initializer.data;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.*;

import java.util.List;

public class RootsTubersData {

    private RootsTubersData() {
    }

    public static List<FoodKnowledge> build() {

        return List.of(

                FoodFactory.create(
                        "Attiéké",
                        FoodCategory.ROOT_AND_TUBER,
                        68,
                        false,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Semoule de manioc fermentée très populaire en Afrique de l'Ouest.",
                        "À accompagner de poisson et de légumes.",
                        List.of("Fonio", "Mil"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Manioc",
                        FoodCategory.ROOT_AND_TUBER,
                        46,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Tubercule riche en glucides.",
                        "À consommer avec une source de protéines.",
                        List.of("Patate douce"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Patate douce",
                        FoodCategory.ROOT_AND_TUBER,
                        44,
                        true,
                        false,
                        true,
                        true,
                        true,
                        RecommendationLevel.RECOMMENDED,
                        "Très riche en vitamine A et en fibres.",
                        "Excellente alternative aux féculents raffinés.",
                        List.of("Manioc"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Igname",
                        FoodCategory.ROOT_AND_TUBER,
                        54,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Tubercule largement consommé en Afrique.",
                        "À privilégier bouilli plutôt que frit.",
                        List.of("Patate douce"),
                        FoodOrigin.AFRICAN
                ),

                FoodFactory.create(
                        "Pomme de terre",
                        FoodCategory.ROOT_AND_TUBER,
                        78,
                        false,
                        false,
                        false,
                        false,
                        true,
                        RecommendationLevel.LIMIT,
                        "Indice glycémique élevé.",
                        "Éviter les frites.",
                        List.of("Patate douce"),
                        FoodOrigin.BOTH
                ),

                FoodFactory.create(
                        "Banane plantain",
                        FoodCategory.ROOT_AND_TUBER,
                        60,
                        true,
                        false,
                        false,
                        true,
                        true,
                        RecommendationLevel.MODERATE,
                        "Très consommée en Afrique.",
                        "Préférer cuite au four plutôt que frite.",
                        List.of("Patate douce"),
                        FoodOrigin.AFRICAN
                )

        );

    }

}