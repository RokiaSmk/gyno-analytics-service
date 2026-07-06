package com.rokiasamake.analyticsservice.nutrition.engine.calculators;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GlycemicIndexCalculator {

    public Double calculate(List<FoodKnowledge> foods){

        return foods.stream()

                .filter(food -> food.getGlycemicIndex() != null)

                .mapToInt(FoodKnowledge::getGlycemicIndex)

                .average()

                .orElse(0);

    }

}