package com.rokiasamake.analyticsservice.healthInsight.engine.generators;

import org.springframework.stereotype.Component;

@Component
public class RiskLevelGenerator {

    public String generate(Integer score){

        if(score >= 80){
            return "LOW";
        }

        if(score >= 60){
            return "MODERATE";
        }

        if(score >= 40){
            return "HIGH";
        }

        return "VERY_HIGH";

    }

}