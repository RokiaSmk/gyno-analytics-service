package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class NutritionInsightGenerator {

    public String generate(
            Double nutritionScore
    ){

        if(nutritionScore >= 80){

            return "Votre alimentation est globalement équilibrée.";

        }

        if(nutritionScore >= 60){

            return "Votre alimentation peut être améliorée.";

        }

        return "Votre alimentation nécessite une attention particulière.";

    }

}