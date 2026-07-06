package com.rokiasamake.analyticsservice.nutrition.engine.calculators;

import com.rokiasamake.analyticsservice.nutrition.entity.FoodKnowledge;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NutrientCalculator {

    public Integer calculateFiberScore(List<FoodKnowledge> foods){

        return (int) foods.stream()

                .filter(FoodKnowledge::getRichInFiber)

                .count();

    }

    public Integer calculateProteinScore(List<FoodKnowledge> foods){

        return (int) foods.stream()

                .filter(FoodKnowledge::getRichInProtein)

                .count();

    }

    public Integer calculateAntiInflammatoryScore(List<FoodKnowledge> foods){

        return (int) foods.stream()

                .filter(FoodKnowledge::getAntiInflammatory)

                .count();

    }

}