package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class RecommendationGenerator {

    public String generate(
            Integer healthScore,
            Double nutritionScore
    ){

        if(healthScore >= 80){

            return "Continuez vos bonnes habitudes.";

        }

        if(nutritionScore < 60){

            return "Essayez d'augmenter votre consommation d'aliments riches en fibres et de limiter les aliments à indice glycémique élevé.";

        }

        return "Poursuivez le suivi de votre cycle et maintenez une alimentation équilibrée.";

    }

}