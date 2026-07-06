package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class SymptomInsightGenerator {

    public String generate(
            Integer totalSymptoms,
            String dominantSymptom
    ){

        if(totalSymptoms > 20){

            return "Vous avez enregistré un nombre élevé de symptômes.";

        }

        return "Les symptômes enregistrés restent modérés.";

    }

}