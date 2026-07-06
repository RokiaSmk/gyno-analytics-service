package com.rokiasamake.analyticsservice.nutrition.engine.calculators;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NutritionScoreCalculator {

    public Integer calculate(List<FoodKnowledge> foods){

        if(foods.isEmpty()){
            return 0;
        }

        int total = 0;

        for(FoodKnowledge food : foods){

            switch (food.getRecommendationLevel()){

                case RECOMMENDED -> total += 3;

                case MODERATE -> total += 2;

                case LIMIT -> total += 1;

                case AVOID -> total += 0;
            }

        }

        return Math.min(
                100,
                (total * 100) / (foods.size() * 3)
        );

    }

}