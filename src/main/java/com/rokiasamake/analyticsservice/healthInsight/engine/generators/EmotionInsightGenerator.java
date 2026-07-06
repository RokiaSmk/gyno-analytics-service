package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class EmotionInsightGenerator {

    public String generate(String dominantMood){

        if(dominantMood == null){
            return "Aucune donnée émotionnelle disponible.";
        }

        return switch (dominantMood){

            case "STRESSED" ->
                    "Le stress est fréquemment observé.";

            case "ANXIOUS" ->
                    "Une tendance à l'anxiété est observée.";

            case "HAPPY" ->
                    "Votre humeur est globalement positive.";

            default ->
                    "Votre humeur est relativement stable.";

        };
    }
}