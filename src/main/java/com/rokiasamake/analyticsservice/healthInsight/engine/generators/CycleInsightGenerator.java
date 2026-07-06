package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class CycleInsightGenerator {

    public String generate(
            Double regularity,
            Double variability
    ){

        if(regularity >= 80){

            return "Vos cycles semblent réguliers.";

        }

        if(variability > 10){

            return "Une forte variabilité est observée entre vos cycles.";

        }

        return "Votre cycle présente une régularité intermédiaire.";

    }

}